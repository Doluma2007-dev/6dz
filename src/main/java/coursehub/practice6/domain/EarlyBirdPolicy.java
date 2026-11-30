package coursehub.practice6.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;

/** Скидка действует до момента until включительно. */
public record EarlyBirdPolicy(Instant until, BigDecimal percent, RoundingMode mode) {
    public Money apply(Money base, Instant purchasedAt) {
        if (purchasedAt.isAfter(until)) return base;
        return base.subtract(base.percentage(percent, mode));
    }
}
