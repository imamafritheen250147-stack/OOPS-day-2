
abstract class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }

    abstract double calculateSalary();
}

class PermanentEmployee extends Employee {
    double basic;

    PermanentEmployee(String name, double basic) {
        super(name);
        this.basic = basic;
    }

    double calculateSalary() {
        return basic + 5000;
    }
}

class ContractEmployee extends Employee {
    double dailyPay;
    int days;

    ContractEmployee(String name, double dailyPay, int days) {
        super(name);
        this.dailyPay = dailyPay;
        this.days = days;
    }

    double calculateSalary() {
        return dailyPay * days;
    }
}

public class AbstractEmployee {
    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee("Arun", 30000);
        Employee e2 = new ContractEmployee("Bala", 1000, 20);

        System.out.println(e1.name + ": " + e1.calculateSalary());
        System.out.println(e2.name + ": " + e2.calculateSalary());
    }
}
