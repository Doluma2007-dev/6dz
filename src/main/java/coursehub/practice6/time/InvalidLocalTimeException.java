package coursehub.practice6.time;

import java.time.LocalDateTime;
import java.time.ZoneId;

public class InvalidLocalTimeException extends RuntimeException {
    public InvalidLocalTimeException(LocalDateTime local, ZoneId zone) {
        super("Локальное время " + local + " не существует в зоне " + zone + " (переход на летнее время)");
    }
}
