
class College {
    static class Department {
        void display() {
            System.out.println("Department: CSE");
            System.out.println("Year: Second Year");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        College.Department d =
            new College.Department();

        d.display();
    }
}
