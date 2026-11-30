package coursehub.practice6.domain;

import java.util.Objects;

public record CourseOffering(CourseTitle title, Money basePrice, WebinarSeriesPlan plan) {
    public CourseOffering {
        Objects.requireNonNull(title); Objects.requireNonNull(basePrice); Objects.requireNonNull(plan);
    }
}
