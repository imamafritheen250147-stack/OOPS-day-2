
import java.util.*;

class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Employee> list = new ArrayList<>();

        list.add(new Employee("Kumar"));
        list.add(new Employee("Arun"));
        list.add(new Employee("Bala"));

        Collections.sort(list,
            new Comparator<Employee>() {
                public int compare(Employee e1, Employee e2) {
                    return e1.name.compareTo(e2.name);
                }
            });

        for (Employee e : list) {
            System.out.println(e.name);
        }
    }
}
