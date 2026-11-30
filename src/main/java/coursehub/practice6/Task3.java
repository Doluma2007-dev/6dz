package coursehub.practice6;

import coursehub.practice6.strings.CourseCode;

/** Задание 3: regex с группами. */
public class Task3 {
    public static void main(String[] args) {
        String[][] cases = {
            {"JAVA-101", "валидно"}, {"SQL-1000", "валидно"}, {"JAVA-10", "мало цифр"}, {"JAVA-10001", "много цифр"},
            {"java-101", "нижний регистр"}, {"JAVA101", "нет дефиса"}, {" JAVA-101", "пробел в начале"},
            {"JAVA-101 ", "пробел в конце"}, {"JAVA-101\n", "перевод строки"}, {"JAVA\u2013101", "en dash"},
            {"\u0408AVA-101", "кириллическая Ј"}, {"JAVA-\u0661\u0660\u0661", "арабско-индийские цифры"},
            {"JAVA-\uFF11\uFF10\uFF11", "полноширинные цифры"}, {"JAVA-101\u00A0", "NBSP"}, {"", "пусто"}
        };
        for (String[] c : cases) {
            var r = CourseCode.parse(c[0]);
            System.out.printf("%-16s %-8s %s%n", "'" + c[0].replace("\n", "\\n").replace("\u00A0", "<NBSP>") + "'",
                r.isPresent() ? "OK" : "REJECT", c[1] + r.map(x -> " -> " + x).orElse(""));
        }
    }
}
