
import java.util.*;

interface CheckNumber {
    boolean check(int n);
}

public class EvenOddLambda {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CheckNumber obj = n -> n % 2 == 0;

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (obj.check(n))
            System.out.println("Even Number");
        else
            System.out.println("Odd Number");

        sc.close();
    }
}
