package coursehub.practice6.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Currency;
import java.util.List;
import java.util.Objects;

/** Задание 14: неизменяемые деньги. Масштаб = число знаков валюты, поэтому equals содержательный. */
public final class Money implements Comparable<Money> {
    private final BigDecimal amount;
    private final Currency currency;

    private Money(BigDecimal amount, Currency currency) { this.amount = amount; this.currency = currency; }

    /** Округление передаётся явно. */
    public static Money of(BigDecimal amount, Currency currency, RoundingMode mode) {
        Objects.requireNonNull(amount); Objects.requireNonNull(currency); Objects.requireNonNull(mode);
        return new Money(amount.setScale(currency.getDefaultFractionDigits(), mode), currency);
    }

    /** Строго: лишние знаки -> ArithmeticException. */
    public static Money of(String amount, String currencyCode) {
        return of(new BigDecimal(amount), Currency.getInstance(currencyCode), RoundingMode.UNNECESSARY);
    }

    public BigDecimal amount() { return amount; }
    public Currency currency() { return currency; }

    private void requireSame(Money o) {
        if (!currency.equals(o.currency)) throw new IllegalArgumentException("Смешение валют: " + currency + " и " + o.currency);
    }

    public Money add(Money o) { requireSame(o); return new Money(amount.add(o.amount), currency); }
    public Money subtract(Money o) { requireSame(o); return new Money(amount.subtract(o.amount), currency); }

    public Money percentage(BigDecimal percent, RoundingMode mode) {
        return of(amount.multiply(percent).divide(BigDecimal.valueOf(100)), currency, mode);
    }

    /** amount * numerator / denominator. */
    public Money proportion(long numerator, long denominator, RoundingMode mode) {
        if (denominator <= 0) throw new IllegalArgumentException("denominator");
        BigDecimal r = amount.multiply(BigDecimal.valueOf(numerator))
            .divide(BigDecimal.valueOf(denominator), currency.getDefaultFractionDigits(), mode);
        return new Money(r, currency);
    }

    /** Делит по весам без потери минорных единиц; остаток — по одной единице с первых частей. */
    public List<Money> allocate(int... weights) {
        long sumW = 0;
        for (int w : weights) { if (w < 0) throw new IllegalArgumentException("вес < 0"); sumW += w; }
        if (sumW == 0) throw new IllegalArgumentException("сумма весов = 0");
        int digits = currency.getDefaultFractionDigits();
        long minor = amount.movePointRight(digits).longValueExact();
        long sign = Long.signum(minor);
        long abs = Math.abs(minor);
        long[] parts = new long[weights.length];
        long used = 0;
        for (int i = 0; i < weights.length; i++) {
            parts[i] = Math.multiplyExact(abs, (long) weights[i]) / sumW;
            used += parts[i];
        }
        long rest = abs - used;
        for (int i = 0; rest > 0; i = (i + 1) % parts.length) {
            if (weights[i] > 0) { parts[i]++; rest--; }
        }
        List<Money> result = new ArrayList<>();
        for (long p : parts) result.add(new Money(BigDecimal.valueOf(sign * p, digits), currency));
        return result;
    }

    @Override public int compareTo(Money o) { requireSame(o); return amount.compareTo(o.amount); }
    @Override public boolean equals(Object o) {
        return o instanceof Money m && currency.equals(m.currency) && amount.equals(m.amount);
    }
    @Override public int hashCode() { return Objects.hash(amount, currency); }
    @Override public String toString() { return amount.toPlainString() + " " + currency.getCurrencyCode(); }
}
