package coursehub.practice6.numbers;

import java.util.Map;
import java.util.Objects;
import java.util.OptionalInt;

/** Задание 4: явный контракт вместо неявного unboxing null. */
public final class IntegerPolicy {
    private IntegerPolicy() {}

    /** map и key не null; отсутствие значения -> defaultValue. */
    public static int scoreOrDefault(Map<String, Integer> map, String key, int defaultValue) {
        Objects.requireNonNull(map, "map");
        Objects.requireNonNull(key, "key");
        Integer v = map.get(key);
        return v != null ? v : defaultValue;
    }

    /** «Нет значения» выражено типом. */
    public static OptionalInt findScore(Map<String, Integer> map, String key) {
        Objects.requireNonNull(map, "map");
        Integer v = map.get(Objects.requireNonNull(key, "key"));
        return v == null ? OptionalInt.empty() : OptionalInt.of(v);
    }

    /** Сравнение обёрток по значению, без опоры на кэш -128..127. */
    public static boolean sameValue(Integer a, Integer b) { return Objects.equals(a, b); }
}
