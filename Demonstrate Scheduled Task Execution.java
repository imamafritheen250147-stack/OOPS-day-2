
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        ScheduledExecutorService scheduler =
            Executors.newSingleThreadScheduledExecutor();

        final int[] count = {0};

        Runnable task = () -> {
            count[0]++;

            System.out.println("Reminder " + count[0]);

            if (count[0] == 3) {
                scheduler.shutdown();
            }
        };

        scheduler.scheduleAtFixedRate(
            task, 0, 1, TimeUnit.SECONDS
        );
    }
}
