import java.util.*;

public class ShoppingCart {
    public static void main(String[] args) {

        HashSet<Integer> products = new HashSet<>();

        products.add(101);
        products.add(102);
        products.add(103);
        products.add(101);

        System.out.println("Unique Products: " + products);
        System.out.println("Contains 102: " +
                products.contains(102));
        System.out.println("Total Products: " +
                products.size());
    }
}
