package coursehub.practice6.numbers;

import coursehub.practice6.numbers.RandomSampleService.RandomSource;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class NumbersTest {
    @Test void unboxingNullThrows() {
        Map<String, Integer> m = new HashMap<>();
        assertThrows(NullPointerException.class, () -> { int x = m.get("missing"); });
    }

    @Test void integerPolicyContract() {
        Map<String, Integer> m = new HashMap<>();
        m.put("alice", 90);
        assertEquals(90, IntegerPolicy.scoreOrDefault(m, "alice", 0));
        assertEquals(0, IntegerPolicy.scoreOrDefault(m, "bob", 0));
        assertEquals(OptionalInt.empty(), IntegerPolicy.findScore(m, "bob"));
        assertEquals(OptionalInt.of(90), IntegerPolicy.findScore(m, "alice"));
        assertThrows(NullPointerException.class, () -> IntegerPolicy.scoreOrDefault(m, null, 0));
        assertTrue(IntegerPolicy.sameValue(1000, 1000));
    }

    @Test void bigDecimalRepresentations() {
        assertNotEquals(new BigDecimal("0.1"), DecimalDemo.exactFromDouble(0.1));
        assertEquals(new BigDecimal("0.1"), DecimalDemo.viaValueOf(0.1));
        assertEquals(new BigDecimal("0.1"), DecimalDemo.fromText("0.1"));
        assertEquals(new BigDecimal("99.39"), DecimalDemo.total(List.of("19.99", "29.90", "49.50")));
        assertNotEquals(new BigDecimal("2.0"), new BigDecimal("2.00"));
        assertEquals(0, new BigDecimal("2.0").compareTo(new BigDecimal("2.00")));
    }

    @Test void discountSumsExactly() {
        List<BigDecimal> prices = List.of(new BigDecimal("10.00"), new BigDecimal("10.00"), new BigDecimal("10.00"));
        List<BigDecimal> r = DiscountAllocator.allocate(new BigDecimal("10.00"), prices, RoundingMode.DOWN);
        assertEquals(List.of(new BigDecimal("3.34"), new BigDecimal("3.33"), new BigDecimal("3.33")), r);
    }

    @Test void discountProperty() {
        Random rnd = new Random(7);
        for (int iter = 0; iter < 2000; iter++) {
            int n = 1 + rnd.nextInt(6);
            List<BigDecimal> prices = new ArrayList<>();
            long sumCents = 0;
            for (int i = 0; i < n; i++) { long c = 1 + rnd.nextInt(5000); sumCents += c; prices.add(BigDecimal.valueOf(c, 2)); }
            BigDecimal target = BigDecimal.valueOf((long) (rnd.nextDouble() * sumCents), 2);
            for (RoundingMode mode : new RoundingMode[]{RoundingMode.DOWN, RoundingMode.HALF_UP, RoundingMode.HALF_EVEN, RoundingMode.UP}) {
                List<BigDecimal> shares = DiscountAllocator.allocate(target, prices, mode);
                assertEquals(target, shares.stream().reduce(BigDecimal.ZERO, BigDecimal::add));
                for (BigDecimal s : shares) assertTrue(s.signum() >= 0);
                assertEquals(shares, DiscountAllocator.allocate(target, prices, mode));
            }
        }
    }

    @Test void discountRejectsBadInput() {
        List<BigDecimal> prices = List.of(new BigDecimal("5.00"));
        assertThrows(IllegalArgumentException.class, () -> DiscountAllocator.allocate(new BigDecimal("6.00"), prices, RoundingMode.DOWN));
        assertThrows(ArithmeticException.class, () -> DiscountAllocator.allocate(new BigDecimal("1.005"), prices, RoundingMode.DOWN));
    }

    @Test void seededRandomIsReproducible() {
        RandomSource s = RandomSampleService.seeded(42);
        int[] a = new RandomSampleService(s).sample(20, 50, 101);
        int[] b = new RandomSampleService(RandomSampleService.seeded(42)).sample(20, 50, 101);
        assertArrayEquals(a, b);
        for (int v : a) assertTrue(v >= 50 && v < 101);
        assertFalse(java.util.Arrays.equals(a, new RandomSampleService(RandomSampleService.seeded(43)).sample(20, 50, 101)));
    }

    @Test void statsAndMath() {
        SampleStats st = SampleStats.of(new int[]{1, 2, 4});
        assertEquals(1, st.min());
        assertEquals(4, st.max());
        assertEquals(2L, st.roundedMean());
        assertEquals(0, st.sumMod7());
        assertEquals(-2L, Math.round(-2.5));
        assertEquals(2, Math.floorMod(-7, 3));
        assertEquals(-1, -7 % 3);
        assertThrows(IllegalArgumentException.class, () -> SampleStats.of(new int[0]));
    }
}
