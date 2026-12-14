
import java.util.*;

public class LinkedListQueue {
    public static void main(String[] args) {

        Queue<Integer> tokens = new LinkedList<>();

        tokens.offer(101);
        tokens.offer(102);
        tokens.offer(103);

        System.out.println("Waiting Tokens: " + tokens);

        System.out.println("Served Token: " + tokens.poll());

        System.out.println("Remaining Tokens: " + tokens);
    }
}
