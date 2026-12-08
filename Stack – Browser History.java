
import java.util.*;

public class BrowserHistory {
    public static void main(String[] args) {

        Stack<String> history = new Stack<>();

        history.push("Google");
        history.push("YouTube");
        history.push("Wikipedia");

        System.out.println("History: " + history);

        System.out.println("Current Page: " +
                history.peek());

        history.pop();

        System.out.println("After Back: " +
                history.peek());
    }
}
