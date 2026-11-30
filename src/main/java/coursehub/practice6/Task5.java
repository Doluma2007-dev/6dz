package coursehub.practice6;

import coursehub.practice6.numbers.DecimalDemo;

import java.util.List;

/** Задание 5: BigDecimal без сюрприза double. */
public class Task5 {
    public static void main(String[] args) {
        System.out.println("new BigDecimal(0.1)     = " + DecimalDemo.exactFromDouble(0.1));
        System.out.println("BigDecimal.valueOf(0.1) = " + DecimalDemo.viaValueOf(0.1));
        System.out.println("new BigDecimal(\"0.1\")   = " + DecimalDemo.fromText("0.1"));
        System.out.println("Три курса: " + DecimalDemo.total(List.of("19.99", "29.90", "49.50")));
        System.out.println("double-конструктор хранит двоичное приближение; valueOf идёт через Double.toString; строка точна.");
    }
}
