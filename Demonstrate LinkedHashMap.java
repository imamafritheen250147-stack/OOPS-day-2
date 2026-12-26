
import java.util.*;

public class Main {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> students =
            new LinkedHashMap<>();

        students.put(101, "Arun");
        students.put(102, "Bala");
        students.put(103, "Kumar");

        for (Map.Entry<Integer, String> e :
                students.entrySet()) {
            System.out.println(
                e.getKey() + " : " + e.getValue()
            );
        }
    }
}
