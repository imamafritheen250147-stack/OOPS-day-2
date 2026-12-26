
import java.util.*;

public class Main {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        pq.add(75);
        pq.add(95);
        pq.add(85);
        pq.add(60);

        System.out.println("Marks in Descending Order:");

        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}
