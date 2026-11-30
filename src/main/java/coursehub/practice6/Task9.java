package coursehub.practice6;

import coursehub.practice6.time.WebinarSchedule;

import java.time.Duration;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/** Задание 9: Period против Duration. */
public class Task9 {
    public static void main(String[] args) {
        ZonedDateTime start = ZonedDateTime.of(2025, 3, 29, 12, 0, 0, 0, ZoneId.of("Europe/Berlin"));
        ZonedDateTime day = WebinarSchedule.plusCalendarDays(start, 1);
        ZonedDateTime h24 = WebinarSchedule.plusElapsed(start, Duration.ofHours(24));
        System.out.println("+1 календарный день: " + day + " (прошло " + Duration.between(start, day) + ")");
        System.out.println("+24 часа           : " + h24);
        System.out.println("Подписка — Period (календарный срок); timeout — Duration (точное время).");
    }
}
