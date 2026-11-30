package coursehub.practice6.numbers;

import java.security.SecureRandom;
import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;

/** Задание 7: источник случайности подменяется — production vs детерминированный тестовый. */
public final class RandomSampleService {
    public interface RandomSource { RandomGenerator create(); }

    public static RandomSource production() { return SecureRandom::new; }
    public static RandomSource seeded(long seed) {
        return () -> RandomGeneratorFactory.of("L64X128MixRandom").create(seed);
    }

    private final RandomSource source;

    public RandomSampleService(RandomSource source) { this.source = source; }

    /** Значения в [lowInclusive; highExclusive). */
    public int[] sample(int size, int lowInclusive, int highExclusive) {
        if (size <= 0 || lowInclusive >= highExclusive) throw new IllegalArgumentException();
        RandomGenerator g = source.create();
        int[] r = new int[size];
        for (int i = 0; i < size; i++) r[i] = g.nextInt(lowInclusive, highExclusive);
        return r;
    }
}
