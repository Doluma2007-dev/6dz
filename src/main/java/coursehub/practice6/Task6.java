package coursehub.practice6;

import coursehub.practice6.numbers.DiscountAllocator;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/** Задание 6: масштаб и округление. */
public class Task6 {
    public static void main(String[] args) {
        List<BigDecimal> prices = List.of(new BigDecimal("19.99"), new BigDecimal("29.90"), new BigDecimal("49.50"));
        for (RoundingMode m : new RoundingMode[]{RoundingMode.DOWN, RoundingMode.HALF_UP, RoundingMode.HALF_EVEN}) {
            List<BigDecimal> r = DiscountAllocator.allocate(new BigDecimal("15.55"), prices, m);
            System.out.println(m + ": " + r + " сумма=" + r.stream().reduce(BigDecimal.ZERO, BigDecimal::add));
        }
    }
}
