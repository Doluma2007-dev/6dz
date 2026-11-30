package coursehub.practice6.time;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import java.util.Objects;

/** Задание 10: строгий разбор dd.MM.uuuu. */
public final class DateParser {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.uuuu", Locale.ROOT)
        .withResolverStyle(ResolverStyle.STRICT);

    private DateParser() {}

    public static LocalDate parse(String field, String value) {
        Objects.requireNonNull(field, "field");
        Objects.requireNonNull(value, "value");
        try {
            return LocalDate.parse(value, FORMAT);   // требует разобрать всю строку
        } catch (DateTimeParseException e) {
            throw new InvalidDateFieldException(field, value, e);
        }
    }
}
