package coursehub.practice6.domain;

import java.math.RoundingMode;
import java.time.Instant;

/** Возврат пропорционален занятиям, которые ещё не начались; режим округления явный. */
public final class RefundService {
    public Money refund(Purchase purchase, Instant now, RoundingMode mode) {
        if (now.isBefore(purchase.at())) throw new IllegalArgumentException("возврат раньше покупки");
        WebinarSeriesPlan plan = purchase.offering().plan();
        return purchase.paid().proportion(plan.remaining(now), plan.total(), mode);
    }
}
