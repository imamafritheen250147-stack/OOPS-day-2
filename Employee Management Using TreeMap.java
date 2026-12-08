
import java.util.*;

public class EmployeeTreeMap {
    public static void main(String[] args) {

        TreeMap<Integer, String> employees = new TreeMap<>();

        employees.put(103, "Arun");
        employees.put(101, "Imam");
        employees.put(102, "Rahul");

        System.out.println("Employee Details:");

        for (Map.Entry<Integer, String> e :
                employees.entrySet()) {
            System.out.println(e.getKey() + " : " +
                    e.getValue());
        }

        System.out.println("Employee 102: " +
                employees.get(102));
    }
}
