
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            int a = sc.nextInt();

            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            int result = a / b;

            System.out.println("Result: " + result);

        } catch (InputMismatchException e) {
            System.out.println("Invalid Input");

        } catch (ArithmeticException e) {
            System.out.println("Cannot Divide by Zero");

        } finally {
            sc.close();
        }
    }
}
