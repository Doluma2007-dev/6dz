package coursehub.practice6.domain;

import java.text.Normalizer;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;

/** Задание 13: display value отделён от search key. */
public record CourseTitle(String display, String searchKey) {
    private static final Pattern SPACES = Pattern.compile("[\\p{Z}\\s]+");

    public static CourseTitle of(String raw) {
        Objects.requireNonNull(raw, "raw");
        String display = SPACES.matcher(raw).replaceAll(" ").strip();
        if (display.isEmpty()) throw new IllegalArgumentException("пустое название");
        String key = Normalizer.normalize(raw, Normalizer.Form.NFKC);
        key = SPACES.matcher(key).replaceAll(" ").strip().toLowerCase(Locale.ROOT);
        return new CourseTitle(display, key);
    }

    public boolean sameSearchKey(CourseTitle other) { return searchKey.equals(other.searchKey); }
}
