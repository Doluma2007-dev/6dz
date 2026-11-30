package coursehub.practice6;

import coursehub.practice6.domain.CourseTitle;

import java.util.Locale;

/** Задание 13: нормализованный поиск. */
public class Task13 {
    public static void main(String[] args) {
        for (String raw : new String[]{"  Java   Basics ", "JAVA basics", "\uFF2Aava\u00A0Basics"}) {
            CourseTitle t = CourseTitle.of(raw);
            System.out.println("display='" + t.display() + "', key='" + t.searchKey() + "'");
        }
        System.out.println("Конфликт ключей: " + CourseTitle.of("Java Basics").sameSearchKey(CourseTitle.of("JAVA  basics")));
        System.out.println("tr locale: " + "TITLE".toLowerCase(Locale.forLanguageTag("tr")) + ", ROOT: " + "TITLE".toLowerCase(Locale.ROOT));
    }
}
