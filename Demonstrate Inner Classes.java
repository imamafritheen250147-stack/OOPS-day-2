
class College {
    String collegeName = "RIT";

    class Department {
        void display() {
            System.out.println("College: " + collegeName);
            System.out.println("Department: CSE");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        College c = new College();

        College.Department d = c.new Department();

        d.display();
    }
}
