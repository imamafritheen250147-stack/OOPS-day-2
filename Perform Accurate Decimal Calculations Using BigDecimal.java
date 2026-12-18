
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        BigDecimal price1 = new BigDecimal("125.50");
        BigDecimal price2 = new BigDecimal("250.75");

        BigDecimal total = price1.add(price2);

        System.out.println("Total Amount: " + total);
    }
}
