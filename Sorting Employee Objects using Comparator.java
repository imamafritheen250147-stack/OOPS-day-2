
import java.util.*;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class EmployeeSorting {
    public static void main(String[] args) {

        ArrayList<Employee> list = new ArrayList<>();

        list.add(new Employee("Arun", 30000));
        list.add(new Employee("Bala", 20000));
        list.add(new Employee("Kumar", 40000));

        Comparator<Employee> c =
            Comparator.comparingInt(e -> e.salary);

        list.sort(c);

        System.out.println("Employees by Salary:");

        for (Employee e : list) {
            System.out.println(e.name + " " + e.salary);
        }
    }
}
