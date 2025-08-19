package com;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Abstract Class (Interface)
abstract class BankingInterface {
	public abstract void register(String username, String password);

    public abstract void deposit(double amount);

    public abstract String makePayment(double amount, String paymentMode);

    public abstract boolean verifyPayment(String transactionId);
}
//PaymentService Class for handling payment logic
class PaymentService {

 public String processPayment(double amount, String paymentMode) {
     String transactionId = "TXN" + System.currentTimeMillis();

     if (paymentMode.equalsIgnoreCase("creditcard")) {
         System.out.println(" Processing Credit Card payment of rupees" + amount);
     } else if (paymentMode.equalsIgnoreCase("debitcard")) {
    	 System.out.println(" Processing Debit Card payment of rupees" + amount);
     } else if (paymentMode.equalsIgnoreCase("upi")) {
         System.out.println(" Processing UPI payment of rupees" + amount);
     } else {
         System.out.println(" Invalid payment mode: " + paymentMode);
         return null;
     }

     // Simulate successful payment
     return transactionId;
 }	 
    	 
 public boolean confirmPayment(String transactionId) {
     System.out.println(" Verifying Transaction ID: " + transactionId);
     return transactionId != null && !transactionId.isEmpty();
 }
} 
class MyBank extends BankingInterface {

    private Map<String, String> users = new HashMap<>();
    private double balance = 0;
    private PaymentService paymentService = new PaymentService();

    @Override
    public void register(String username, String password) {
        users.put(username, password);
        System.out.println(" User '" + username + "' registered successfully.");
    }
     

@Override
public void deposit(double amount) {
    if (amount <= 0) {
        System.out.println("Invalid deposit amount.");
        return;
    }
    balance += amount;
    System.out.println(" Deposited: rupees" + amount + " | Current Balance: rupees" + balance);
}

@Override
public String makePayment(double amount, String paymentMode) {
    if (balance >= amount) {
        String transactionId = paymentService.processPayment(amount, paymentMode);
        if (transactionId != null) {
            balance -= amount;
            System.out.println(" Payment of rupees" + amount + " successful. Transaction ID: " + transactionId);
            return transactionId;
        } else {
            System.out.println(" Payment failed due to invalid mode.");
        }
    } else {
        System.out.println("Insufficient balance to make payment.");
    }
    return null;
}

@Override
public boolean verifyPayment(String transactionId) {
    boolean verified = paymentService.confirmPayment(transactionId);
    if (verified) {
        System.out.println("Transaction " + transactionId + " verified successfully.");
    } else {
        System.out.println(" Transaction verification failed.");
    }
    return verified;
}
}
public class Main {
	 public static void main(String[] args) {
	        MyBank bank = new MyBank();
	        Scanner scanner = new Scanner(System.in);

	        System.out.println(" Welcome to MyBank!");

	        // Register
	        System.out.print("Enter username to register: ");
	        String username = scanner.nextLine();
	        System.out.print("Enter password: ");
	        String password = scanner.nextLine();
	        bank.register(username, password);

	        // Deposit
	        System.out.print("Enter deposit amount: ");
	        double depositAmount = scanner.nextDouble();
	        scanner.nextLine();  // consume newline
	        bank.deposit(depositAmount);

	        // Make Payment
	        System.out.print("Enter payment amount: ");
	        double paymentAmount = scanner.nextDouble();
	        scanner.nextLine();  // consume newline

	        System.out.print("Enter payment mode (creditcard/debitcard/upi): ");
	        String paymentMode = scanner.nextLine();

	        String txnId = bank.makePayment(paymentAmount, paymentMode);

	        // Verify Payment
	        if (txnId != null) {
	            System.out.print("Do you want to verify the transaction? (yes/no): ");
	            String choice = scanner.nextLine();
	            if (choice.equalsIgnoreCase("yes")) {
	                bank.verifyPayment(txnId);
	            }
	        }

	        scanner.close();
	        System.out.println(" Thank you for using MyBank!");
	    }
	}

