
import java.util.*;

class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }
}

public class EmployeeSorting {
    public static void main(String[] args) {

        ArrayList<Employee> list = new ArrayList<>();

        list.add(new Employee("Rahul"));
        list.add(new Employee("Arun"));
        list.add(new Employee("Imam"));

        Collections.sort(list,
                Comparator.comparing(e -> e.name));

        System.out.println("Employees in Alphabetical Order:");

        for (Employee e : list) {
            System.out.println(e.name);
        }
    }
}
