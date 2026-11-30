package coursehub.practice6;

import coursehub.practice6.numbers.IntegerPolicy;

import java.util.HashMap;
import java.util.Map;

/** Задание 4: autoboxing и null. */
public class Task4 {
    public static void main(String[] args) {
        Map<String, Integer> scores = new HashMap<>();
        scores.put("alice", 90);
        try { int s = scores.get("bob"); System.out.println(s); }
        catch (NullPointerException e) { System.out.println("NPE при unboxing null"); }
        Integer a = 127, b = 127, c = 128, d = 128;
        System.out.println("127==127: " + (a == b) + ", 128==128: " + (c == d) + " (кэш — деталь реализации)");
        System.out.println("sameValue(128,128): " + IntegerPolicy.sameValue(c, d));
        System.out.println("bob по умолчанию: " + IntegerPolicy.scoreOrDefault(scores, "bob", 0)
            + ", Optional: " + IntegerPolicy.findScore(scores, "bob"));
    }
}
