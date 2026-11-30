package coursehub.practice6.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MoneyTest {
    @Test void addSubtract() {
        assertEquals(Money.of("100.00", "EUR"), Money.of("99.99", "EUR").add(Money.of("0.01", "EUR")));
        assertEquals(Money.of("99.98", "EUR"), Money.of("99.99", "EUR").subtract(Money.of("0.01", "EUR")));
    }

    @Test void currenciesNeverMix() {
        assertThrows(IllegalArgumentException.class, () -> Money.of("1.00", "EUR").add(Money.of("1.00", "USD")));
        assertNotEquals(Money.of("2.50", "EUR"), Money.of("2.50", "USD"));
    }

    @Test void equalityIsByValue() {
        assertEquals(Money.of("2.5", "EUR"), Money.of("2.50", "EUR"));
        assertEquals(Money.of("2.5", "EUR").hashCode(), Money.of("2.50", "EUR").hashCode());
    }

    @Test void roundingIsExplicit() {
        assertThrows(ArithmeticException.class, () -> Money.of("1.005", "EUR"));
        Money p = Money.of("99.99", "EUR");
        assertEquals(Money.of("15.00", "EUR"), p.percentage(new BigDecimal("15"), RoundingMode.HALF_UP));
        assertEquals(Money.of("14.99", "EUR"), p.percentage(new BigDecimal("15"), RoundingMode.DOWN));
    }

    @Test void allocationKeepsEveryMinorUnit() {
        assertEquals(List.of(Money.of("33.34", "EUR"), Money.of("33.33", "EUR"), Money.of("33.33", "EUR")),
            Money.of("100.00", "EUR").allocate(1, 1, 1));
        assertEquals(List.of(Money.of("0.02", "EUR"), Money.of("0.03", "EUR")), Money.of("0.05", "EUR").allocate(3, 7));
        assertEquals(List.of(Money.of("334", "JPY"), Money.of("333", "JPY"), Money.of("333", "JPY")), Money.of("1000", "JPY").allocate(1, 1, 1));
        assertEquals(List.of(Money.of("-0.02", "EUR"), Money.of("-0.01", "EUR")), Money.of("-0.03", "EUR").allocate(1, 1));
        assertThrows(IllegalArgumentException.class, () -> Money.of("1.00", "EUR").allocate(0, 0));
    }

    @Test void courseTitleSearchKey() {
        CourseTitle a = CourseTitle.of("  Java   Basics ");
        CourseTitle b = CourseTitle.of("\uFF2Aava\u00A0BASICS");
        assertEquals("Java Basics", a.display());
        assertEquals("java basics", a.searchKey());
        assertTrue(a.sameSearchKey(b));
        assertNotEquals(a.display(), b.display());
        assertThrows(IllegalArgumentException.class, () -> CourseTitle.of("   "));
    }
}
