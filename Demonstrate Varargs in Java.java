
public class Main {

    static int calculateTotal(int... marks) {
        int sum = 0;

        for (int m : marks) {
            sum += m;
        }

        return sum;
    }

    public static void main(String[] args) {
        int total = calculateTotal(80, 90, 85, 95);

        System.out.println("Total Marks: " + total);
    }
}
