package coursehub.practice6.numbers;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Задание 6: распределение скидки так, чтобы сумма долей точно равнялась скидке. */
public final class DiscountAllocator {
    private static final int SCALE = 2;
    private static final BigDecimal CENT = new BigDecimal("0.01");

    private DiscountAllocator() {}

    /**
     * 1) пропорциональные доли с явным режимом округления;
     * 2) остаток (в копейках, любого знака) раздаётся по одной копейке позициям по порядку индекса;
     *    при уменьшении позиции с нулевой долей пропускаются. Результат детерминирован.
     */
    public static List<BigDecimal> allocate(BigDecimal totalDiscount, List<BigDecimal> prices, RoundingMode mode) {
        Objects.requireNonNull(totalDiscount); Objects.requireNonNull(prices); Objects.requireNonNull(mode);
        BigDecimal target = totalDiscount.setScale(SCALE, RoundingMode.UNNECESSARY);
        BigDecimal sum = prices.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        if (prices.isEmpty() || sum.signum() <= 0) throw new IllegalArgumentException("Нужны позиции с положительной суммой");
        if (target.signum() < 0 || target.compareTo(sum) > 0) throw new IllegalArgumentException("Скидка вне [0; сумма]");

        List<BigDecimal> shares = new ArrayList<>();
        BigDecimal allocated = BigDecimal.ZERO;
        for (BigDecimal p : prices) {
            BigDecimal share = target.multiply(p).divide(sum, SCALE, mode);
            shares.add(share);
            allocated = allocated.add(share);
        }
        int cents = target.subtract(allocated).movePointRight(SCALE).intValueExact();
        BigDecimal step = cents >= 0 ? CENT : CENT.negate();
        int left = Math.abs(cents);
        for (int i = 0; left > 0; i = (i + 1) % shares.size()) {
            if (step.signum() < 0 && shares.get(i).signum() == 0) continue;
            shares.set(i, shares.get(i).add(step));
            left--;
        }
        return shares;
    }
}
