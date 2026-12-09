
class Employee {
    void calculateBonus() {
        System.out.println("General Bonus: Rs.500");
    }
}

class PermanentEmployee extends Employee {
    @Override
    void calculateBonus() {
        System.out.println("Permanent Bonus: Rs.2000");
    }
}

class ContractEmployee extends Employee {
    @Override
    void calculateBonus() {
        System.out.println("Contract Bonus: Rs.1000");
    }
}

public class EmployeeBonus {
    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee();
        Employee e2 = new ContractEmployee();

        e1.calculateBonus();
        e2.calculateBonus();
    }
}
