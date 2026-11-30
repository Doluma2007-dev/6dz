package coursehub.practice6.time;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

/** Задание 8: календарные правила на LocalDate (иммутабельно: результат всегда присваивается). */
public final class StudyCalendar {
    private StudyCalendar() {}

    public static List<LocalDate> moduleStarts(LocalDate courseStart, int modules, int weeksPerModule) {
        List<LocalDate> r = new ArrayList<>();
        for (int i = 0; i < modules; i++) r.add(courseStart.plusWeeks((long) i * weeksPerModule));
        return r;
    }

    /** Конец курса, сдвинутый назад до рабочего дня. */
    public static LocalDate lastStudyDay(LocalDate courseStart, int totalWeeks) {
        LocalDate end = courseStart.plusWeeks(totalWeeks).minusDays(1);
        while (end.getDayOfWeek() == DayOfWeek.SATURDAY || end.getDayOfWeek() == DayOfWeek.SUNDAY) end = end.minusDays(1);
        return end;
    }

    public static boolean containsLeapDay(LocalDate startInclusive, LocalDate endInclusive) {
        for (int y = startInclusive.getYear(); y <= endInclusive.getYear(); y++) {
            if (Year.isLeap(y)) {
                LocalDate d = LocalDate.of(y, 2, 29);
                if (!d.isBefore(startInclusive) && !d.isAfter(endInclusive)) return true;
            }
        }
        return false;
    }

    /** Подписка — календарный срок (Period), а не количество часов. */
    public static LocalDate subscriptionEnd(LocalDate start, Period term) { return start.plus(term); }
}
