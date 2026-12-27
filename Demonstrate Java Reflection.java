
import java.lang.reflect.*;

class Student {
    void display() {
        System.out.println("Student Details");
    }

    void calculate() {
        System.out.println("Calculating Marks");
    }
}

public class Main {
    public static void main(String[] args) {
        Class<?> c = Student.class;

        System.out.println("Class Name: " + c.getName());

        System.out.println("Methods:");

        Method[] methods = c.getDeclaredMethods();

        for (Method m : methods) {
            System.out.println(m.getName());
        }
    }
}
