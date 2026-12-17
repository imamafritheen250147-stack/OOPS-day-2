
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        Optional<String> name = Optional.empty();

        String result = name.orElse("Unknown Student");

        System.out.println("Student Name: " + result);
    }
}
