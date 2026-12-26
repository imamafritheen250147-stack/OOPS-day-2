
class Address {
    String city;

    Address(String city) {
        this.city = city;
    }
}

class Student {
    String name;
    Address address;

    Student(String name, Address address) {
        this.name = name;
        this.address = address;
    }
}

public class Main {
    public static void main(String[] args) {
        Address a = new Address("Chennai");
        Student s1 = new Student("Imam", a);

        // Shallow copy
        Student s2 = new Student(s1.name, s1.address);

        // Deep copy
        Student s3 = new Student(
            s1.name,
            new Address(s1.address.city)
        );

        s1.address.city = "Madurai";

        System.out.println("Original: " + s1.address.city);
        System.out.println("Shallow Copy: " + s2.address.city);
        System.out.println("Deep Copy: " + s3.address.city);
    }
}
