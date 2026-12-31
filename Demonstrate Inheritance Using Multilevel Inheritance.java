
class Person {
    void displayPerson() {
        System.out.println("Person Details");
    }
}

class Student extends Person {
    void displayStudent() {
        System.out.println("Student Name: Imam");
    }
}

class Result extends Student {
    void displayResult() {
        System.out.println("Marks: 90");
    }
}

public class Main {
    public static void main(String[] args) {
        Result r = new Result();

        r.displayPerson();
        r.displayStudent();
        r.displayResult();
    }
}
