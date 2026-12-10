
class Student<T> {
    T data;

    Student(T data) {
        this.data = data;
    }

    void display() {
        System.out.println("Student Details: " + data);
    }
}

public class GenericStudent {
    public static void main(String[] args) {

        Student<String> s1 = new Student<>("Imam");
        Student<Integer> s2 = new Student<>(147);

        s1.display();
        s2.display();
    }
}
