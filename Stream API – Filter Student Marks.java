
import java.util.*;
import java.util.stream.*;

public class StreamFilter {
    public static void main(String[] args) {

        List<Integer> marks =
                Arrays.asList(65, 85, 90, 72, 95, 78);

        System.out.println("Marks above or equal to 80:");

        marks.stream()
             .filter(m -> m >= 80)
             .forEach(System.out::println);
    }
}
