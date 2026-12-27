
import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> products = new ArrayList<>();

        products.add("Laptop");
        products.add("Mouse");
        products.add("Keyboard");

        Iterator<String> it = products.iterator();

        while (it.hasNext()) {
            String item = it.next();

            if (item.equals("Mouse")) {
                it.remove();
            }
        }

        System.out.println("Updated Products: " + products);
    }
}
