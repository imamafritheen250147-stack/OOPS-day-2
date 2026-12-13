
import java.util.*;

public class TaskScheduling {
    public static void main(String[] args) {

        PriorityQueue<Integer> tasks = new PriorityQueue<>();

        tasks.add(3);
        tasks.add(1);
        tasks.add(4);
        tasks.add(2);

        System.out.println("Processing Order:");

        while (!tasks.isEmpty()) {
            System.out.println(tasks.poll());
        }
    }
}
