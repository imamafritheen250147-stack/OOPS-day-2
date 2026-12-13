
import java.util.*;

public class MethodReferenceDemo {
    public static void main(String[] args) {

        List<String> names =
                Arrays.asList("Imam", "Arun", "Rahul");

        System.out.println("Student Names:");

        names.forEach(System.out::println);
    }
}
