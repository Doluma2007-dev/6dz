package coursehub.practice6.domain;

import java.time.Instant;

/** Цена зависит только от Instant покупки, не от зоны пользователя и не от default zone сервера. */
public final class PricingService {
    private final EarlyBirdPolicy earlyBird;

    public PricingService(EarlyBirdPolicy earlyBird) { this.earlyBird = earlyBird; }

    public Money priceAt(CourseOffering offering, Instant at) { return earlyBird.apply(offering.basePrice(), at); }

    public Purchase buy(CourseOffering offering, Instant at) {
        return new Purchase(offering, priceAt(offering, at), at);
    }
}
