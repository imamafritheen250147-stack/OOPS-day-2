
import java.util.*;

class Student implements Comparable<Student> {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public int compareTo(Student s) {
        return this.marks - s.marks;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student("Arun", 85));
        list.add(new Student("Bala", 70));
        list.add(new Student("Kumar", 95));

        Collections.sort(list);

        for (Student s : list) {
            System.out.println(s.name + " - " + s.marks);
        }
    }
}
