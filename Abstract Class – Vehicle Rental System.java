
abstract class Vehicle {
    abstract void calculateRent();
}

class Car extends Vehicle {
    void calculateRent() {
        int days = 3;
        int rate = 1000;
        System.out.println("Car Rent: Rs." +
                (days * rate));
    }
}

class Bike extends Vehicle {
    void calculateRent() {
        int days = 3;
        int rate = 500;
        System.out.println("Bike Rent: Rs." +
                (days * rate));
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        v1.calculateRent();
        v2.calculateRent();
    }
}
