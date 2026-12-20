
class Employee {
    void bonus() {
        System.out.println("General Employee Bonus");
    }
}

class Manager extends Employee {
    void bonus() {
        System.out.println("Manager Bonus: 10000");
    }
}

class Developer extends Employee {
    void bonus() {
        System.out.println("Developer Bonus: 5000");
    }
}

public class Main {
    public static void main(String[] args) {
        Employee e;

        e = new Manager();
        e.bonus();

        e = new Developer();
        e.bonus();
    }
}
