package coursehub.practice6.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.*;
import java.util.TimeZone;

import static org.junit.jupiter.api.Assertions.*;

/** Задание 15: цена и возврат вокруг границ времени. */
class CourseHubScenarioTest {
    private static final ZoneId BERLIN = ZoneId.of("Europe/Berlin");
    private static final Instant DEADLINE = ZonedDateTime.of(2026, 1, 31, 23, 59, 59, 0, BERLIN).toInstant();

    private static CourseOffering offering(String price, String cur, WebinarSeriesPlan plan) {
        return new CourseOffering(CourseTitle.of("Java Basics"), Money.of(price, cur), plan);
    }

    private static PricingService pricing(String percent) {
        return new PricingService(new EarlyBirdPolicy(DEADLINE, new BigDecimal(percent), RoundingMode.HALF_UP));
    }

    private static WebinarSeriesPlan threeSessions() {
        return WebinarSeriesPlan.weekly(LocalDateTime.of(2026, 3, 2, 19, 0), BERLIN, 3, Duration.ofHours(1));
    }

    @Test void earlyBirdBoundary() {
        CourseOffering o = offering("100.00", "EUR", threeSessions());
        PricingService s = pricing("20");
        assertEquals(Money.of("80.00", "EUR"), s.priceAt(o, DEADLINE.minusNanos(1)));
        assertEquals(Money.of("80.00", "EUR"), s.priceAt(o, DEADLINE));
        assertEquals(Money.of("100.00", "EUR"), s.priceAt(o, DEADLINE.plusNanos(1)));
    }

    @Test void priceDoesNotDependOnDefaultZone() {
        CourseOffering o = offering("100.00", "EUR", threeSessions());
        TimeZone original = TimeZone.getDefault();
        try {
            TimeZone.setDefault(TimeZone.getTimeZone("Asia/Tokyo"));
            Money tokyo = pricing("20").priceAt(o, DEADLINE);
            TimeZone.setDefault(TimeZone.getTimeZone("America/Los_Angeles"));
            assertEquals(tokyo, pricing("20").priceAt(o, DEADLINE));
        } finally {
            TimeZone.setDefault(original);
        }
    }

    @Test void differentCurrencies() {
        assertEquals(Money.of("90.00", "USD"), pricing("10").priceAt(offering("100.00", "USD", threeSessions()), DEADLINE));
        assertEquals(Money.of("13500", "JPY"), pricing("10").priceAt(offering("15000", "JPY", threeSessions()), DEADLINE));
        assertThrows(IllegalArgumentException.class, () ->
            pricing("10").priceAt(offering("1.00", "USD", threeSessions()), DEADLINE).add(Money.of("1.00", "EUR")));
    }

    @Test void refundIsProportionalToRemainingSessions() {
        WebinarSeriesPlan plan = threeSessions();
        Purchase p = pricing("0").buy(offering("100.00", "EUR", plan), DEADLINE.plusSeconds(10));
        RefundService r = new RefundService();
        Instant afterFirst = plan.sessions().get(0).start().plusSeconds(1);
        assertEquals(Money.of("66.67", "EUR"), r.refund(p, afterFirst, RoundingMode.HALF_UP));
        assertEquals(Money.of("66.66", "EUR"), r.refund(p, afterFirst, RoundingMode.DOWN));
        assertEquals(Money.of("0.00", "EUR"), r.refund(p, plan.sessions().get(2).end(), RoundingMode.HALF_UP));
        assertEquals(Money.of("100.00", "EUR"), r.refund(p, p.at(), RoundingMode.HALF_UP));
        assertThrows(IllegalArgumentException.class, () -> r.refund(p, p.at().minusSeconds(1), RoundingMode.HALF_UP));
    }

    @Test void refundInJpyHasNoFraction() {
        WebinarSeriesPlan plan = threeSessions();
        Purchase p = pricing("0").buy(offering("1000", "JPY", plan), DEADLINE.plusSeconds(10));
        assertEquals(Money.of("667", "JPY"),
            new RefundService().refund(p, plan.sessions().get(0).start().plusSeconds(1), RoundingMode.HALF_UP));
    }

    @Test void refundAcrossDstUsesInstants() {
        WebinarSeriesPlan plan = WebinarSeriesPlan.weekly(LocalDateTime.of(2025, 3, 23, 19, 0), BERLIN, 3, Duration.ofHours(1));
        assertEquals(Duration.ofHours(167), Duration.between(plan.sessions().get(0).start(), plan.sessions().get(1).start()));
        assertEquals(2, plan.remaining(plan.sessions().get(0).start()));
        assertEquals(1, plan.remaining(plan.sessions().get(1).start()));
    }

    @Test void gapSessionIsShifted() {
        WebinarSeriesPlan plan = WebinarSeriesPlan.weekly(LocalDateTime.of(2025, 3, 30, 2, 30), BERLIN, 1, Duration.ofHours(1));
        assertEquals(3, plan.sessions().get(0).start().atZone(BERLIN).getHour());
    }

    @Test void leapDaySession() {
        WebinarSeriesPlan plan = WebinarSeriesPlan.weekly(LocalDateTime.of(2028, 2, 22, 19, 0), BERLIN, 3, Duration.ofHours(1));
        assertEquals(LocalDate.of(2028, 2, 29), plan.sessions().get(1).start().atZone(BERLIN).toLocalDate());
    }

    @Test void emptySeriesRejected() {
        assertThrows(IllegalArgumentException.class, () -> new WebinarSeriesPlan(BERLIN, java.util.List.of()));
    }
}
