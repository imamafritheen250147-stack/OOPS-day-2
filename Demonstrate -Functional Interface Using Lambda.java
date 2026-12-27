
@FunctionalInterface
interface Calculator {
    int multiply(int a, int b);
}

public class Main {
    public static void main(String[] args) {
        Calculator c = (a, b) -> a * b;

        int result = c.multiply(5, 4);

        System.out.println("Multiplication: " + result);
    }
}
