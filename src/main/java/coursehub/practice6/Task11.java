package coursehub.practice6;

import coursehub.practice6.time.WebinarSchedule;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.TimeZone;

/** Задание 11: Instant и пользовательская зона. */
public class Task11 {
    public static void main(String[] args) {
        ZoneId organizer = ZoneId.of("Europe/Berlin");
        Instant webinar = ZonedDateTime.of(2026, 6, 15, 19, 0, 0, 0, organizer).toInstant();
        System.out.println("Instant: " + webinar);
        for (String z : new String[]{"Europe/Berlin", "America/New_York", "Asia/Tokyo"}) {
            System.out.println(z + ": " + WebinarSchedule.inZone(webinar, ZoneId.of(z)));
        }
        TimeZone original = TimeZone.getDefault();
        try {
            for (String id : new String[]{"Europe/Berlin", "Asia/Tokyo"}) {
                TimeZone.setDefault(TimeZone.getTimeZone(id));
                System.out.println("default=" + id + " -> дата (неявно): " + LocalDate.ofInstant(webinar, ZoneId.systemDefault()));
            }
        } finally { TimeZone.setDefault(original); }
        System.out.println("Явно по зоне организатора: " + LocalDate.ofInstant(webinar, organizer));
    }
}
