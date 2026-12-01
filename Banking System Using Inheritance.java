
class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: Rs." + balance);
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    void showType() {
        System.out.println("Account Type: Savings");
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    void showType() {
        System.out.println("Account Type: Current");
    }
}

public class BankingInheritance {
    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount(101, 5000);
        CurrentAccount c = new CurrentAccount(102, 8000);

        s.showType();
        s.display();

        System.out.println();

        c.showType();
        c.display();
    }
}
