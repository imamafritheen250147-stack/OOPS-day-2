
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        Optional<String> name =
            Optional.of("Imam");

        Optional<String> empty =
            Optional.empty();

        name.ifPresent(n ->
            System.out.println("Name: " + n)
        );

        empty.ifPresent(n ->
            System.out.println("Name: " + n)
        );
    }
}
