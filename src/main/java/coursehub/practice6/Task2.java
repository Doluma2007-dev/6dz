package coursehub.practice6;

import coursehub.practice6.strings.ReportBuilder;

/** Задание 2: сборка строки (учебный замер, не JMH). */
public class Task2 {
    public static void main(String[] args) {
        ReportBuilder.withPlus(500); ReportBuilder.withBuilder(500);   // прогрев
        long t1 = System.nanoTime(); String a = ReportBuilder.withPlus(10_000); long plus = System.nanoTime() - t1;
        long t2 = System.nanoTime(); String b = ReportBuilder.withBuilder(10_000); long sb = System.nanoTime() - t2;
        System.out.println("Равны: " + a.equals(b));
        System.out.printf("'+': %d мс; StringBuilder: %d мс (один запуск, не JMH)%n", plus / 1_000_000, sb / 1_000_000);
        System.out.println("String неизменяем: '+' в цикле копирует всю строку на каждой итерации (O(n^2)).");
    }
}
