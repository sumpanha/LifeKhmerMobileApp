package com.lifekhmer.medication.service;

import com.lifekhmer.accounts.entity.User;
import com.lifekhmer.accounts.repository.UserRepository;
import com.lifekhmer.common.exception.BadRequestException;
import com.lifekhmer.medication.dto.request.MedicationRequest;
import com.lifekhmer.medication.dto.response.MedicationResponse;
import com.lifekhmer.medication.entity.Medication;
import com.lifekhmer.medication.repository.MedicationLogRepository;
import com.lifekhmer.medication.repository.MedicationRepository;
import com.lifekhmer.medication.service.impl.MedicationServiceImpl;
import com.lifekhmer.security.CurrentUserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MedicationServiceTest {

    @Mock
    private MedicationRepository medicationRepository;
    @Mock
    private MedicationLogRepository medicationLogRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private CurrentUserService currentUserService;

    @InjectMocks
    private MedicationServiceImpl medicationService;

    private User user;
    private UUID userId;

    @BeforeEach
    void setUp() {
        userId = UUID.randomUUID();
        user = new User();
        user.setId(userId);
        user.setFullName("Chann Sok");
    }

    @Test
    void testCreateMedicationSuccess() {
        when(currentUserService.getCurrentUserId()).thenReturn(userId);
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        Medication saved = new Medication();
        saved.setId(UUID.randomUUID());
        saved.setUser(user);
        saved.setName("Amoxicillin");
        saved.setDosage("500mg");
        saved.setFrequency("3 times daily");
        saved.setInstructions("Take after meals");
        saved.setStartDate(LocalDate.now());
        saved.setActive(true);

        when(medicationRepository.save(any(Medication.class))).thenReturn(saved);

        MedicationRequest request = new MedicationRequest(
                "Amoxicillin",
                "500mg",
                "3 times daily",
                "Take after meals",
                LocalDate.now(),
                LocalDate.now().plusDays(7),
                true
        );

        MedicationResponse response = medicationService.createMedication(request);

        assertThat(response).isNotNull();
        assertThat(response.name()).isEqualTo("Amoxicillin");
        assertThat(response.dosage()).isEqualTo("500mg");
        assertThat(response.active()).isTrue();
        verify(medicationRepository).save(any(Medication.class));
    }

    @Test
    void createMedicationMarksExpiredMedicationInactiveInResponse() {
        when(currentUserService.getCurrentUserId()).thenReturn(userId);
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        Medication saved = new Medication();
        saved.setId(UUID.randomUUID());
        saved.setUser(user);
        saved.setName("Old Antibiotic");
        saved.setDosage("500mg");
        saved.setFrequency("Once daily");
        saved.setStartDate(LocalDate.now().minusDays(10));
        saved.setEndDate(LocalDate.now().minusDays(1));
        saved.setActive(true);
        when(medicationRepository.save(any(Medication.class))).thenReturn(saved);

        MedicationRequest request = new MedicationRequest(
                "Old Antibiotic",
                "500mg",
                "Once daily",
                null,
                LocalDate.now().minusDays(10),
                LocalDate.now().minusDays(1),
                true
        );

        MedicationResponse response = medicationService.createMedication(request);

        assertThat(response.active()).isFalse();
    }

    @Test
    void createMedicationRejectsEndDateBeforeStartDate() {
        MedicationRequest request = new MedicationRequest(
                "Amoxicillin",
                "500mg",
                "Once daily",
                null,
                LocalDate.now(),
                LocalDate.now().minusDays(1),
                true
        );

        assertThatThrownBy(() -> medicationService.createMedication(request))
                .isInstanceOf(BadRequestException.class)
                .hasMessageContaining("End date");
        verify(medicationRepository, never()).save(any());
    }

    @Test
    void listMedicationsClampsInvalidPagination() {
        when(currentUserService.getCurrentUserId()).thenReturn(userId);
        when(medicationRepository.findByUserId(eq(userId), any(Pageable.class)))
                .thenReturn(Page.empty());

        medicationService.listMedications(-2, 0);

        ArgumentCaptor<Pageable> captor = ArgumentCaptor.forClass(Pageable.class);
        verify(medicationRepository).findByUserId(eq(userId), captor.capture());
        assertThat(captor.getValue().getPageNumber()).isZero();
        assertThat(captor.getValue().getPageSize()).isEqualTo(1);
    }

}
