package coursehub.practice6.domain;

import java.time.Instant;

public record Purchase(CourseOffering offering, Money paid, Instant at) {}
