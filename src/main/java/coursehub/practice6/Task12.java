package coursehub.practice6;

import coursehub.practice6.time.InvalidLocalTimeException;
import coursehub.practice6.time.LocalDateTimeResolver;
import coursehub.practice6.time.LocalDateTimeResolver.GapPolicy;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/** Задание 12: DST (Europe/Berlin, 2025). */
public class Task12 {
    public static void main(String[] args) {
        ZoneId berlin = ZoneId.of("Europe/Berlin");
        LocalDateTime gap = LocalDateTime.of(2025, 3, 30, 2, 30);
        System.out.println("gap, ZonedDateTime.of: " + ZonedDateTime.of(gap, berlin));
        try { LocalDateTimeResolver.resolve(gap, berlin, GapPolicy.REJECT); }
        catch (InvalidLocalTimeException e) { System.out.println("REJECT: " + e.getMessage()); }
        System.out.println("SHIFT_FORWARD: " + LocalDateTimeResolver.resolve(gap, berlin, GapPolicy.SHIFT_FORWARD));
        ZonedDateTime o = LocalDateTimeResolver.resolve(LocalDateTime.of(2025, 10, 26, 2, 30), berlin, GapPolicy.REJECT);
        System.out.println("overlap ранний: " + o + ", поздний: " + o.withLaterOffsetAtOverlap());
        ZonedDateTime b = ZonedDateTime.of(2025, 3, 30, 1, 30, 0, 0, berlin);
        System.out.println("01:30 + 1ч = " + b.plusHours(1));
        ZonedDateTime d = ZonedDateTime.of(2025, 3, 29, 2, 30, 0, 0, berlin);
        System.out.println("29.03 02:30 + 1 день = " + d.plusDays(1) + ", + 24ч = " + d.plusHours(24));
    }
}
