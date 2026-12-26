
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> marks =
            Arrays.asList(45, 75, 90, 35, 60);

        long count = marks.stream()
            .filter(m -> m >= 50)
            .count();

        System.out.println("Passed Students: " + count);
    }
}
