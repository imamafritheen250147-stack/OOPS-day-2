
sealed class Vehicle permits Car, Bike {
    void display() {
        System.out.println("This is a vehicle");
    }
}

final class Car extends Vehicle {
    void carDetails() {
        System.out.println("Vehicle Type: Car");
    }
}

final class Bike extends Vehicle {
    void bikeDetails() {
        System.out.println("Vehicle Type: Bike");
    }
}

public class SealedDemo {
    public static void main(String[] args) {
        Car c = new Car();
        Bike b = new Bike();

        c.display();
        c.carDetails();

        b.display();
        b.bikeDetails();
    }
}
