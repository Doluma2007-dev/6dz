package coursehub.practice6;

import coursehub.practice6.domain.Money;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Задание 14: Money. */
public class Task14 {
    public static void main(String[] args) {
        Money p = Money.of("99.99", "EUR");
        System.out.println("add/subtract: " + p.add(Money.of("0.01", "EUR")) + " / " + p.subtract(Money.of("0.01", "EUR")));
        System.out.println("15% HALF_UP: " + p.percentage(new BigDecimal("15"), RoundingMode.HALF_UP)
            + ", DOWN: " + p.percentage(new BigDecimal("15"), RoundingMode.DOWN));
        System.out.println("allocate 100.00 по 1:1:1: " + Money.of("100.00", "EUR").allocate(1, 1, 1));
        System.out.println("JPY 1000 по 1:1:1: " + Money.of("1000", "JPY").allocate(1, 1, 1));
        try { p.add(Money.of("1.00", "USD")); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
