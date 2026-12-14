
class Student {
    String name;
    int rollNo;

    Student() {
        this("Unknown", 0);
    }

    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }
}

public class ConstructorChaining {
    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student("Imam", 147);

        s1.display();

        System.out.println();

        s2.display();
    }
}
