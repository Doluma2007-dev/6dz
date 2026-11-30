package coursehub.practice6.time;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/**
 * Задание 12: политика DST.
 * Пропущенное (gap) время: REJECT при вводе организатором, SHIFT_FORWARD при генерации серии.
 * Повторённое (overlap) время: всегда ранний offset.
 */
public final class LocalDateTimeResolver {
    public enum GapPolicy { REJECT, SHIFT_FORWARD }

    private LocalDateTimeResolver() {}

    public static ZonedDateTime resolve(LocalDateTime local, ZoneId zone, GapPolicy policy) {
        if (zone.getRules().getValidOffsets(local).isEmpty()) {
            if (policy == GapPolicy.REJECT) throw new InvalidLocalTimeException(local, zone);
            return ZonedDateTime.of(local, zone);        // сдвиг вперёд на длину gap
        }
        return ZonedDateTime.ofLocal(local, zone, null).withEarlierOffsetAtOverlap();
    }
}
