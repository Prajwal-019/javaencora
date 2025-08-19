package mymain;
abstract class Bank {
    int id;
    double amount;

    Bank(int id, double amount) {
        this.id = id;
        this.amount = amount;
    }

    abstract void deposit(double money);

    void displayBalance() {
        System.out.println("Bank ID: " + id + ", Balance: " + amount);
    }
}

class BankOne extends Bank {
    BankOne(int id, double amount) {
        super(id, amount);
    }

    @Override
    void deposit(double money) {
        amount += money;
        System.out.println("BankOne deposit successful: " + money);
    }
} 

class BankTwo extends Bank {
    BankTwo(int id, double amount) {
        super(id, amount);
    }

    @Override
    void deposit(double money) {
        amount += money;
        System.out.println("BankTwo deposit successful: " + money);
    }
}
public class MainBank {
	public static void main(String[] args) {
        BankOne b1 = new BankOne(101, 5000);
        BankTwo b2 = new BankTwo(202, 10000);

        b1.displayBalance();
        b1.deposit(1500);
        b1.displayBalance();

	System.out.println("-----");

    b2.displayBalance();
    b2.deposit(2500);
    b2.displayBalance();
}
}
