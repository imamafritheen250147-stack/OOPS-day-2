
import java.util.*;

public class Main {
    public static void main(String[] args) {
        TreeSet<Integer> reg = new TreeSet<>();

        reg.add(147);
        reg.add(125);
        reg.add(160);
        reg.add(147);

        System.out.println("Registration Numbers:");

        for (int n : reg) {
            System.out.println(n);
        }
    }
}
