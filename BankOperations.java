import java.util.Scanner;

public class BankOperations {
    private User user;
    private TransactionHistory history;
    private Scanner scanner;

    public BankOperations(User user, TransactionHistory history, Scanner scanner) {
        this.user = user;
        this.history = history;
        this.scanner = scanner;
    }

    public void deposit() {
        System.out.print("Enter amount to deposit: ₹");
        double amount = scanner.nextDouble();
        user.deposit(amount);
        history.add("Deposit", amount);
        System.out.println(" ₹" + amount + " deposited successfully.");
    }

    public void withdraw() {
        System.out.print("Enter amount to withdraw: ₹");
        double amount = scanner.nextDouble();
        if (user.withdraw(amount)) {
            history.add("Withdraw", amount);
            System.out.println(" ₹" + amount + " withdrawn successfully.");
        } else {
            System.out.println(" Insufficient balance.");
        }
    }

    public void transfer(User receiver) {
        System.out.print("Enter amount to transfer: ₹");
        double amount = scanner.nextDouble();
        if (user.transfer(receiver, amount)) {
            history.add("Transfer to " + receiver.getUserId(), amount);
            System.out.println(" ₹" + amount + " transferred to " + receiver.getUserId());
        } else {
            System.out.println(" Transfer failed. Insufficient balance.");
        }
    }

    public void showBalance() {
        System.out.println(" Current Balance: ₹" + user.getBalance());
    }
}