package coursehub.practice6.strings;

/** Задание 2: сборка строки. String неизменяем: + в цикле создаёт новый объект на каждой итерации. */
public final class ReportBuilder {
    private ReportBuilder() {}

    private static String row(int i) { return "Row " + i + ": course report line\n"; }

    public static String withPlus(int rows) {
        String report = "";
        for (int i = 0; i < rows; i++) report += row(i);
        return report;
    }

    public static String withBuilder(int rows) {
        StringBuilder sb = new StringBuilder(rows * 32);
        for (int i = 0; i < rows; i++) sb.append(row(i));
        return sb.toString();
    }
}
