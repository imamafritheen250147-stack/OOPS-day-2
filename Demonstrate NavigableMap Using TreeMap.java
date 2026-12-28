
import java.util.*;

public class Main {
    public static void main(String[] args) {
        NavigableMap<Integer, Integer> marks =
            new TreeMap<>();

        marks.put(101, 80);
        marks.put(102, 90);
        marks.put(103, 75);
        marks.put(104, 85);

        System.out.println("Student Records: " + marks);

        System.out.println(
            "Lower Entry: " + marks.lowerEntry(103)
        );

        System.out.println(
            "Higher Entry: " + marks.higherEntry(103)
        );
    }
}
