
import java.util.Scanner;

public class ExceptionCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        int a = sc.nextInt();

        System.out.print("Enter Second Number: ");
        int b = sc.nextInt();

        System.out.print("Enter Operator (+ - * /): ");
        char op = sc.next().charAt(0);

        try {
            switch (op) {
                case '+':
                    System.out.println("Result: " + (a + b));
                    break;

                case '-':
                    System.out.println("Result: " + (a - b));
                    break;

                case '*':
                    System.out.println("Result: " + (a * b));
                    break;

                case '/':
                    System.out.println("Result: " + (a / b));
                    break;

                default:
                    System.out.println("Invalid Operator");
            }
        } catch (ArithmeticException e) {
            System.out.println("Cannot Divide by Zero");
        }

        sc.close();
    }
}
