
abstract class Bank {
    abstract double getRate();
}

class SBI extends Bank {
    double getRate() {
        return 6.5;
    }
}

class HDFC extends Bank {
    double getRate() {
        return 7.0;
    }
}

public class Main {
    public static void main(String[] args) {
        Bank b1 = new SBI();
        Bank b2 = new HDFC();

        System.out.println("SBI Rate: " + b1.getRate());
        System.out.println("HDFC Rate: " + b2.getRate());
    }
}
