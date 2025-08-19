package mymain;


class BankAccount {
    private int balance;

    public BankAccount(int initialBalance) {
        this.balance = initialBalance;
    }

    // Deposit method (thread-safe)
    public synchronized void deposit(int amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() + " deposited " + amount + ". New balance: " + balance);
        notify(); // Notify waiting threads (if any)
    }

    // Withdraw method (thread-safe)
    public synchronized void withdraw(int amount) {
        while (balance < amount) {
            try {
                System.out.println(Thread.currentThread().getName() + " waiting to withdraw " + amount + " (Balance: " + balance + ")");
                wait();  // Wait until enough balance
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        balance -= amount;
        System.out.println(Thread.currentThread().getName() + " withdrew " + amount + ". New balance: " + balance);
    }

    public int getBalance() {
        return balance;
    }
}
public class Day7cccccc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 BankAccount account = new BankAccount(1000);

	        // Thread to deposit money
	        Thread depositThread = new Thread(() -> {
	            int[] deposits = {300, 200, 400};
	            for (int amount : deposits) {
	                account.deposit(amount);
	                try {
	                    Thread.sleep(500);  // simulate delay
	                } catch (InterruptedException e) {
	                    e.printStackTrace();
	                }
	            }
	        }, "DepositThread");

	        // Thread to withdraw money
	        Thread withdrawThread = new Thread(() -> {
	            int[] withdrawals = {500, 700, 300};
	            for (int amount : withdrawals) {
	                account.withdraw(amount);
	                try {
	                    Thread.sleep(700);  // simulate delay
	                } catch (InterruptedException e) {
	                    e.printStackTrace();
	                }
	            }
	        }, "WithdrawThread");

	        depositThread.start();
	        withdrawThread.start();
	    }
	
	
}



