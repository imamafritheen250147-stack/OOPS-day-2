
import java.math.BigInteger;

public class BigIntegerDemo {
    public static void main(String[] args) {
        BigInteger a = new BigInteger("987654321987654321");
        BigInteger b = new BigInteger("123456789123456789");

        BigInteger result = a.multiply(b);

        System.out.println("First Number: " + a);
        System.out.println("Second Number: " + b);
        System.out.println("Multiplication: " + result);
    }
}
