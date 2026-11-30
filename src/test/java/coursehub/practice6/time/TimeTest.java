package coursehub.practice6.time;

import coursehub.practice6.time.LocalDateTimeResolver.GapPolicy;
import coursehub.practice6.time.WebinarSchedule.Session;
import org.junit.jupiter.api.Test;

import java.time.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TimeTest {
    private static final ZoneId BERLIN = ZoneId.of("Europe/Berlin");

    @Test void moduleStartsAndLastDay() {
        LocalDate start = LocalDate.of(2028, 1, 31);
        assertEquals(List.of(start, LocalDate.of(2028, 2, 14), LocalDate.of(2028, 2, 28), LocalDate.of(2028, 3, 13)),
            StudyCalendar.moduleStarts(start, 4, 2));
        assertEquals(LocalDate.of(2028, 3, 24), StudyCalendar.lastStudyDay(start, 8));   // 26.03 — воскресенье
    }

    @Test void leapRules() {
        assertTrue(StudyCalendar.containsLeapDay(LocalDate.of(2028, 1, 31), LocalDate.of(2028, 3, 26)));
        assertFalse(StudyCalendar.containsLeapDay(LocalDate.of(2025, 1, 1), LocalDate.of(2025, 12, 31)));
        assertFalse(StudyCalendar.containsLeapDay(LocalDate.of(1900, 1, 1), LocalDate.of(1900, 12, 31)));
        assertEquals(LocalDate.of(2025, 2, 28), StudyCalendar.subscriptionEnd(LocalDate.of(2024, 2, 29), Period.ofYears(1)));
        LocalDate d = LocalDate.of(2025, 1, 1);
        d.plusDays(10);
        assertEquals(LocalDate.of(2025, 1, 1), d);
    }

    @Test void periodVsDurationDiverge() {
        ZonedDateTime start = ZonedDateTime.of(2025, 3, 29, 12, 0, 0, 0, BERLIN);
        ZonedDateTime day = WebinarSchedule.plusCalendarDays(start, 1);
        ZonedDateTime h24 = WebinarSchedule.plusElapsed(start, Duration.ofHours(24));
        assertEquals(12, day.getHour());
        assertEquals(13, h24.getHour());
        assertEquals(Duration.ofHours(23), Duration.between(start, day));
        assertNotEquals(day, h24);
    }

    @Test void strictDateParsing() {
        assertEquals(LocalDate.of(2024, 2, 29), DateParser.parse("d", "29.02.2024"));
        for (String bad : new String[]{"29.02.2025", "31.04.2025", "1.1.2025", "01.01.2025 ", "01.01.2025abc", "2025-01-01", "00.01.2025", "15.13.2025"}) {
            InvalidDateFieldException e = assertThrows(InvalidDateFieldException.class, () -> DateParser.parse("startDate", bad));
            assertEquals("startDate", e.field());
            assertEquals(bad, e.value());
            assertNotNull(e.getCause());
            assertTrue(e.getMessage().contains("startDate") && e.getMessage().contains(bad));
        }
    }

    @Test void instantShownInThreeZones() {
        Instant webinar = ZonedDateTime.of(2026, 6, 15, 19, 0, 0, 0, BERLIN).toInstant();
        assertEquals(Instant.parse("2026-06-15T17:00:00Z"), webinar);
        assertEquals(LocalDate.of(2026, 6, 15), WebinarSchedule.inZone(webinar, ZoneId.of("America/New_York")).toLocalDate());
        assertEquals(LocalDate.of(2026, 6, 16), WebinarSchedule.inZone(webinar, ZoneId.of("Asia/Tokyo")).toLocalDate());
        assertEquals(2, WebinarSchedule.inZone(webinar, ZoneId.of("Asia/Tokyo")).getHour());
    }

    @Test void gapPolicy() {
        LocalDateTime gap = LocalDateTime.of(2025, 3, 30, 2, 30);
        assertThrows(InvalidLocalTimeException.class, () -> LocalDateTimeResolver.resolve(gap, BERLIN, GapPolicy.REJECT));
        ZonedDateTime shifted = LocalDateTimeResolver.resolve(gap, BERLIN, GapPolicy.SHIFT_FORWARD);
        assertEquals(LocalDateTime.of(2025, 3, 30, 3, 30), shifted.toLocalDateTime());
    }

    @Test void overlapUsesEarlierOffset() {
        LocalDateTime overlap = LocalDateTime.of(2025, 10, 26, 2, 30);
        ZonedDateTime z = LocalDateTimeResolver.resolve(overlap, BERLIN, GapPolicy.REJECT);
        assertEquals(ZoneOffset.ofHours(2), z.getOffset());
        assertEquals(ZoneOffset.ofHours(1), z.withLaterOffsetAtOverlap().getOffset());
    }

    @Test void addingHourAcrossGap() {
        ZonedDateTime before = ZonedDateTime.of(2025, 3, 30, 1, 30, 0, 0, BERLIN);
        assertEquals(3, before.plusHours(1).getHour());
        assertEquals(Duration.ofHours(1), Duration.between(before, before.plusHours(1)));
    }

    @Test void weeklySeriesAcrossDst() {
        List<Session> s = WebinarSchedule.weekly(LocalDateTime.of(2025, 3, 23, 19, 0), BERLIN, 3, Duration.ofHours(1), GapPolicy.SHIFT_FORWARD);
        assertEquals(Duration.ofHours(167), Duration.between(s.get(0).start(), s.get(1).start()));
        assertEquals(19, s.get(1).start().atZone(BERLIN).getHour());
        assertEquals(s.get(0).start().plus(Duration.ofHours(1)), s.get(0).end());
    }
}
