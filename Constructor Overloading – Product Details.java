
class Product {
    int id;
    String name;
    double price;

    Product() {
        id = 0;
        name = "Unknown";
        price = 0;
    }

    Product(int id, String name) {
        this.id = id;
        this.name = name;
        price = 100;
    }

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println(id + " " + name + " " + price);
    }
}

public class ConstructorOverloading {
    public static void main(String[] args) {

        Product p1 = new Product();
        Product p2 = new Product(101, "Mouse");
        Product p3 = new Product(102, "Keyboard", 750);

        p1.display();
        p2.display();
        p3.display();
    }
}
