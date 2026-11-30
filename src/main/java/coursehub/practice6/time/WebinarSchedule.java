package coursehub.practice6.time;

import coursehub.practice6.time.LocalDateTimeResolver.GapPolicy;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

/** Задания 9 и 11: момент занятия — Instant, зона — параметр. */
public final class WebinarSchedule {
    public record Session(Instant start, Duration length) {
        public Instant end() { return start.plus(length); }
    }

    private WebinarSchedule() {}

    /** Еженедельно в одно и то же локальное время организатора. */
    public static List<Session> weekly(LocalDateTime firstLocal, ZoneId organizerZone, int count,
                                       Duration length, GapPolicy policy) {
        List<Session> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(new Session(LocalDateTimeResolver.resolve(firstLocal.plusWeeks(i), organizerZone, policy).toInstant(), length));
        }
        return List.copyOf(list);
    }

    public static ZonedDateTime inZone(Instant moment, ZoneId zone) { return moment.atZone(zone); }

    /** «Календарный день» — Period. */
    public static ZonedDateTime plusCalendarDays(ZonedDateTime t, int days) { return t.plus(Period.ofDays(days)); }

    /** «Столько-то часов» — Duration. */
    public static ZonedDateTime plusElapsed(ZonedDateTime t, Duration d) { return t.plus(d); }
}
