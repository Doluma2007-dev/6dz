package coursehub.practice6.strings;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Задание 3: код курса вида JAVA-101. Явные ASCII-классы, полное совпадение через matches(). */
public record CourseCode(String prefix, int number) {
    private static final Pattern PATTERN = Pattern.compile("([A-Z]{2,10})-([0-9]{3,4})");

    public static Optional<CourseCode> parse(String text) {
        if (text == null) return Optional.empty();
        Matcher m = PATTERN.matcher(text);
        if (!m.matches()) return Optional.empty();
        return Optional.of(new CourseCode(m.group(1), Integer.parseInt(m.group(2))));
    }

    public static CourseCode of(String text) {
        return parse(text).orElseThrow(() -> new IllegalArgumentException("Некорректный код курса: '" + text + "'"));
    }
}
