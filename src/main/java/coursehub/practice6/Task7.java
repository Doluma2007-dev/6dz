package coursehub.practice6;

import coursehub.practice6.numbers.RandomSampleService;
import coursehub.practice6.numbers.SampleStats;

import java.util.Arrays;

/** Задание 7: Math и воспроизводимая случайность. */
public class Task7 {
    public static void main(String[] args) {
        int[] a = new RandomSampleService(RandomSampleService.seeded(42)).sample(10, 50, 101);
        int[] b = new RandomSampleService(RandomSampleService.seeded(42)).sample(10, 50, 101);
        System.out.println(Arrays.toString(a) + " повтор равен: " + Arrays.equals(a, b));
        System.out.println(SampleStats.of(a));
        System.out.println("production (SecureRandom): " + Arrays.toString(
            new RandomSampleService(RandomSampleService.production()).sample(5, 0, 100)));
        System.out.println("round(-2.5)=" + Math.round(-2.5) + ", floor(-2.5)=" + Math.floor(-2.5)
            + ", ceil(-2.5)=" + Math.ceil(-2.5) + ", floorMod(-7,3)=" + Math.floorMod(-7, 3));
    }
}
