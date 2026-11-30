package coursehub.practice6.numbers;

import java.math.BigDecimal;
import java.util.List;

/** Задание 5: BigDecimal и double. */
public final class DecimalDemo {
    private DecimalDemo() {}

    public static BigDecimal exactFromDouble(double d) { return new BigDecimal(d); }
    public static BigDecimal viaValueOf(double d) { return BigDecimal.valueOf(d); }
    public static BigDecimal fromText(String s) { return new BigDecimal(s); }

    /** Стоимость курсов: цены только из строк, без double. */
    public static BigDecimal total(List<String> prices) {
        BigDecimal sum = BigDecimal.ZERO;
        for (String p : prices) sum = sum.add(new BigDecimal(p));
        return sum;
    }
}
