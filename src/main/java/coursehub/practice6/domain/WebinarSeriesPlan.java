package coursehub.practice6.domain;

import coursehub.practice6.time.LocalDateTimeResolver.GapPolicy;
import coursehub.practice6.time.WebinarSchedule;
import coursehub.practice6.time.WebinarSchedule.Session;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

/** Задание 15: план серии. Занятия хранятся как Instant, зона организатора нужна только для генерации и показа. */
public final class WebinarSeriesPlan {
    private final ZoneId organizerZone;
    private final List<Session> sessions;

    public WebinarSeriesPlan(ZoneId organizerZone, List<Session> sessions) {
        if (sessions.isEmpty()) throw new IllegalArgumentException("серия без занятий");
        this.organizerZone = organizerZone;
        this.sessions = List.copyOf(sessions);
    }

    public static WebinarSeriesPlan weekly(LocalDateTime firstLocal, ZoneId zone, int count, Duration length) {
        return new WebinarSeriesPlan(zone, WebinarSchedule.weekly(firstLocal, zone, count, length, GapPolicy.SHIFT_FORWARD));
    }

    public ZoneId organizerZone() { return organizerZone; }
    public List<Session> sessions() { return sessions; }
    public int total() { return sessions.size(); }

    /** Занятия, которые ещё не начались к моменту now. */
    public long remaining(Instant now) { return sessions.stream().filter(s -> s.start().isAfter(now)).count(); }
}
