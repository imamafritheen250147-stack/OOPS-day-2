
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DateTimeDemo {
    public static void main(String[] args) {

        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("HH:mm:ss");

        System.out.println("Date: " + date);
        System.out.println("Time: " + time.format(formatter));
    }
}
