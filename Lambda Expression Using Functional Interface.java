
interface Square {
    int calculate(int number);
}

public class LambdaDemo {
    public static void main(String[] args) {

        Square s = (number) -> number * number;

        int n = 5;

        System.out.println("Number: " + n);
        System.out.println("Square: " + s.calculate(n));
    }
}
