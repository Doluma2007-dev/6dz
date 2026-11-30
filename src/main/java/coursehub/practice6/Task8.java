package coursehub.practice6;

import coursehub.practice6.time.StudyCalendar;

import java.time.LocalDate;
import java.time.Period;

/** Задание 8: LocalDate и календарные правила. */
public class Task8 {
    public static void main(String[] args) {
        LocalDate start = LocalDate.of(2028, 1, 31);
        System.out.println("Старты модулей: " + StudyCalendar.moduleStarts(start, 4, 2));
        LocalDate last = StudyCalendar.lastStudyDay(start, 8);
        System.out.println("Последний учебный день: " + last + ", есть 29 февраля: " + StudyCalendar.containsLeapDay(start, last));
        System.out.println("29.02.2024 + 1 год = " + StudyCalendar.subscriptionEnd(LocalDate.of(2024, 2, 29), Period.ofYears(1)));
        LocalDate d = LocalDate.of(2025, 1, 1);
        d.plusDays(10);
        System.out.println("Без присваивания: " + d + ", с присваиванием: " + d.plusDays(10));
    }
}
