package com.lifekhmer.medication.repository;

import com.lifekhmer.medication.entity.Medication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MedicationRepository extends JpaRepository<Medication, UUID> {

    Page<Medication> findByUserId(UUID userId, Pageable pageable);

    @Query("select m from Medication m where m.user.id = :userId and m.active = true "
            + "and m.startDate <= :date and (m.endDate is null or m.endDate >= :date) "
            + "order by m.createdAt desc")
    List<Medication> findActiveByUserIdOnDate(
            @Param("userId") UUID userId,
            @Param("date") LocalDate date
    );

    Optional<Medication> findByIdAndUserId(UUID id, UUID userId);

    long countByUserId(UUID userId);

}
