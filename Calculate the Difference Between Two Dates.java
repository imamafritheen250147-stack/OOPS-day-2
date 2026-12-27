
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Main {
    public static void main(String[] args) {
        LocalDate start = LocalDate.of(2026, 12, 1);
        LocalDate end = LocalDate.of(2026, 12, 16);

        long days = ChronoUnit.DAYS.between(start, end);

        System.out.println("Number of Days: " + days);
    }
}
