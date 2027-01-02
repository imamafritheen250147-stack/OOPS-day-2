
import java.util.BitSet;

public class BitSetDemo {
    public static void main(String[] args) {
        BitSet attendance = new BitSet();

        attendance.set(0);
        attendance.set(2);
        attendance.set(3);
        attendance.set(5);

        System.out.println("Attendance: " + attendance);
        System.out.println("Present Students: " +
                           attendance.cardinality());

        System.out.println("Student 2 Present: " +
                           attendance.get(2));
    }
}
