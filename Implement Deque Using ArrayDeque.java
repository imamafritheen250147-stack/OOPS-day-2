
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Deque<String> dq = new ArrayDeque<>();

        dq.addFirst("Patient A");
        dq.addLast("Patient B");
        dq.addLast("Patient C");

        System.out.println("Deque: " + dq);

        dq.removeFirst();
        dq.removeLast();

        System.out.println("After Removal: " + dq);
    }
}
