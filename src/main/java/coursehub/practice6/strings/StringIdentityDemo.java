package coursehub.practice6.strings;

import java.util.Objects;

/** Задание 1: identity (==) и value (equals) для String. */
public final class StringIdentityDemo {
    private StringIdentityDemo() {}

    public static boolean literalsIdentical() { String a = "java", b = "java"; return a == b; }
    public static boolean newStringIdentical() { String a = "java"; String b = new String("java"); return a == b; }
    public static boolean runtimeConcatIdentical() { String a = "java"; String p = "ja"; String b = p + "va"; return a == b; }
    public static boolean compileTimeConcatIdentical() { String a = "java"; final String p = "ja"; String b = p + "va"; return a == b; }
    public static boolean internIdentical() { String a = "java"; String p = "ja"; String b = (p + "va").intern(); return a == b; }

    /** Правило: текст сравниваем по значению, не опираясь на string pool. */
    public static boolean sameText(String a, String b) { return Objects.equals(a, b); }
}
