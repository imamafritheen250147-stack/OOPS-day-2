
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        ExecutorService ex =
            Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {
            int total = 80 + 90 + 85;
            return total;
        };

        try {
            Future<Integer> result = ex.submit(task);

            System.out.println(
                "Total Marks: " + result.get()
            );

        } catch (Exception e) {
            System.out.println("Task Error");
        } finally {
            ex.shutdown();
        }
    }
}
