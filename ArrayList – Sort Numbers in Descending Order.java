
import java.util.*;

public class DescendingSort {
    public static void main(String[] args) {

        ArrayList<Integer> marks = new ArrayList<>();

        marks.add(75);
        marks.add(95);
        marks.add(60);
        marks.add(85);

        System.out.println("Original Marks: " + marks);

        Collections.sort(marks, Collections.reverseOrder());

        System.out.println("Descending Order: " + marks);
    }
}
