
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> marks =
            Arrays.asList(70, 80, 90);

        List<Integer> updated = marks.stream()
            .map(m -> m + 5)
            .collect(Collectors.toList());

        System.out.println("Original Marks: " + marks);
        System.out.println("Updated Marks: " + updated);
    }
}
