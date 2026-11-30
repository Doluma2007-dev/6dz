package coursehub.practice6;

import coursehub.practice6.domain.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.*;

/**
 * Задание 15: сценарий. Защита типов:
 * Instant — момент занятия/покупки/дедлайна (нет DST-неоднозначности); ZonedDateTime — только генерация серии и показ;
 * LocalDate — календарные даты; Period — календарный срок, Duration — длина занятия; BigDecimal внутри Money — деньги.
 * Проверки — в CourseHubScenarioTest (src/test).
 */
public class Task15 {
    public static void main(String[] args) {
        ZoneId berlin = ZoneId.of("Europe/Berlin");
        WebinarSeriesPlan plan = WebinarSeriesPlan.weekly(LocalDateTime.of(2026, 3, 2, 19, 0), berlin, 3, Duration.ofHours(1));
        CourseOffering offering = new CourseOffering(CourseTitle.of("Java Basics"), Money.of("100.00", "EUR"), plan);
        Instant deadline = ZonedDateTime.of(2026, 1, 31, 23, 59, 59, 0, berlin).toInstant();
        PricingService pricing = new PricingService(new EarlyBirdPolicy(deadline, new BigDecimal("20"), RoundingMode.HALF_UP));

        System.out.println("Цена на границе: " + pricing.priceAt(offering, deadline)
            + ", через 1 нс: " + pricing.priceAt(offering, deadline.plusNanos(1)));
        Purchase p = pricing.buy(offering, deadline.minusSeconds(60));
        Instant afterFirst = plan.sessions().get(0).start().plusSeconds(1);
        System.out.println("Оплачено " + p.paid() + ", возврат после 1-го занятия: "
            + new RefundService().refund(p, afterFirst, RoundingMode.HALF_UP));
        for (String z : new String[]{"Europe/Berlin", "America/New_York", "Asia/Tokyo"}) {
            System.out.println("Первое занятие в " + z + ": " + plan.sessions().get(0).start().atZone(ZoneId.of(z)));
        }
    }
}
