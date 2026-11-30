package coursehub.practice6.numbers;

import java.util.Arrays;

/** Задание 7: границы и округление учебной выборки. */
public record SampleStats(int min, int max, double mean, long roundedMean, int sumMod7) {
    public static SampleStats of(int[] data) {
        if (data.length == 0) throw new IllegalArgumentException("пустая выборка");
        int min = Arrays.stream(data).min().getAsInt();
        int max = Arrays.stream(data).max().getAsInt();
        long sum = Arrays.stream(data).asLongStream().sum();
        double mean = (double) sum / data.length;
        return new SampleStats(min, max, mean, Math.round(mean), (int) Math.floorMod(sum, 7L));
    }
}
