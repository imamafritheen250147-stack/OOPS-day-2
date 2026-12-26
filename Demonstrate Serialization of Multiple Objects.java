
import java.io.*;
import java.util.*;

class Student implements Serializable {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(101, "Arun"));
        list.add(new Student(102, "Bala"));

        try {
            ObjectOutputStream out =
                new ObjectOutputStream(
                    new FileOutputStream("students.dat")
                );

            out.writeObject(list);
            out.close();

            ObjectInputStream in =
                new ObjectInputStream(
                    new FileInputStream("students.dat")
                );

            ArrayList<Student> data =
                (ArrayList<Student>) in.readObject();

            in.close();

            for (Student s : data) {
                System.out.println(s.id + " " + s.name);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
