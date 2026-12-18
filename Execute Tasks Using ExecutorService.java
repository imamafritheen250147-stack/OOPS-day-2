import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        ExecutorService ex =
            Executors.newFixedThreadPool(2);

        ex.submit(() ->
            System.out.println("Task 1 Executed"));

        ex.submit(() ->
            System.out.println("Task 2 Executed"));

        ex.shutdown();
    }
}
