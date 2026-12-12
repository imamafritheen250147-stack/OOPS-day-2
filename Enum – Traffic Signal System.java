
import java.util.*;

enum Signal {
    RED, YELLOW, GREEN
}

public class TrafficSignal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter signal: ");
        String input = sc.nextLine().toUpperCase();

        try {
            Signal s = Signal.valueOf(input);

            switch (s) {
                case RED:
                    System.out.println("STOP");
                    break;

                case YELLOW:
                    System.out.println("WAIT");
                    break;

                case GREEN:
                    System.out.println("GO");
                    break;
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Signal");
        }

        sc.close();
    }
}
