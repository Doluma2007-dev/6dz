package coursehub.practice6.time;

public class InvalidDateFieldException extends RuntimeException {
    private final String field;
    private final String value;

    public InvalidDateFieldException(String field, String value, Throwable cause) {
        super("Поле '" + field + "': некорректная дата '" + value + "' (ожидается dd.MM.uuuu): " + cause.getMessage(), cause);
        this.field = field;
        this.value = value;
    }

    public String field() { return field; }
    public String value() { return value; }
}
