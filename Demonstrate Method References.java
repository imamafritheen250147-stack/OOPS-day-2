
import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        names.add("Arun");
        names.add("Bala");
        names.add("Kumar");

        names.stream().forEach(System.out::println);
    }
}
