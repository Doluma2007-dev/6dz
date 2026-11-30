package coursehub.practice6;

import coursehub.practice6.time.DateParser;
import coursehub.practice6.time.InvalidDateFieldException;

/** Задание 10: строгий DateTimeFormatter. */
public class Task10 {
    public static void main(String[] args) {
        for (String in : new String[]{"29.02.2024", "29.02.2025", "31.04.2025", "1.1.2025", "01.01.2025 ", "01.01.2025abc"}) {
            try { System.out.println("'" + in + "' -> " + DateParser.parse("startDate", in)); }
            catch (InvalidDateFieldException e) {
                System.out.println("'" + in + "' -> ОШИБКА field=" + e.field() + ", value='" + e.value()
                    + "', cause=" + e.getCause().getClass().getSimpleName());
            }
        }
    }
}
