
import java.util.*;

public class RemoveDuplicates {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Imam");
        names.add("Arun");
        names.add("Rahul");
        names.add("Imam");
        names.add("Arun");

        System.out.println("Original List: " + names);

        LinkedHashSet<String> unique =
                new LinkedHashSet<>(names);

        System.out.println("Unique Names: " + unique);
    }
}
