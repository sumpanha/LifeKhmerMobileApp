import 'package:intl/intl.dart';

String formatDate(DateTime date) => DateFormat('MMM d, y').format(date);

String formatDateTime(DateTime date) =>
    DateFormat('MMM d, y • h:mm a').format(date);

String formatTime(DateTime date) => DateFormat('h:mm a').format(date);

String formatApiDate(DateTime date) => DateFormat('yyyy-MM-dd').format(date);

String formatApiDateTime(DateTime date) {
  final day = DateFormat('yyyy-MM-dd').format(date);
  final time = DateFormat('HH:mm:ss').format(date);
  return '${day}T$time';
}

bool isSameDay(DateTime a, DateTime b) =>
    a.year == b.year && a.month == b.month && a.day == b.day;

DateTime dateOnly(DateTime date) => DateTime(date.year, date.month, date.day);

DateTime? parseApiDate(String? value) {
  if (value == null || value.trim().isEmpty) return null;
  final parsed = DateTime.tryParse(value.trim());
  return parsed == null ? null : dateOnly(parsed);
}

DateTime consumedAtForDate(DateTime? selectedDate) {
  final now = DateTime.now();
  if (selectedDate == null) return now;
  final day = dateOnly(selectedDate);
  if (!day.isBefore(dateOnly(now))) return now;
  return DateTime(day.year, day.month, day.day, now.hour, now.minute);
}
