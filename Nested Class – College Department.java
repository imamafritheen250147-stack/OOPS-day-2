
class College {

    static class Department {
        String name;
        int students;

        Department(String name, int students) {
            this.name = name;
            this.students = students;
        }

        void display() {
            System.out.println("Department: " + name);
            System.out.println("Students: " + students);
        }
    }
}

public class NestedClassDemo {
    public static void main(String[] args) {

        College.Department d =
                new College.Department("CSE", 120);

        d.display();
    }
}
