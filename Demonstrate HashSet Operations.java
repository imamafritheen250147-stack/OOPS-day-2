
import java.util.*;

public class Main {
    public static void main(String[] args) {
        HashSet<String> a = new HashSet<>();
        HashSet<String> b = new HashSet<>();

        a.add("Java");
        a.add("Python");
        a.add("C");

        b.add("Java");
        b.add("Python");
        b.add("C++");

        HashSet<String> union = new HashSet<>(a);
        union.addAll(b);

        HashSet<String> intersection = new HashSet<>(a);
        intersection.retainAll(b);

        HashSet<String> difference = new HashSet<>(a);
        difference.removeAll(b);

        System.out.println("Union: " + union);
        System.out.println("Intersection: " + intersection);
        System.out.println("Difference: " + difference);
    }
}
