import java.util.*;

public class ATM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Dummy users
        User user1 = new User("user123", "4321", 5000);
        User user2 = new User("user456", "1234", 3000);

        System.out.println(" Welcome to the ATM");
        System.out.print("Enter User ID: ");
        String enteredId = scanner.nextLine();
        System.out.print("Enter PIN: ");
        String enteredPin = scanner.nextLine();

        User currentUser = null;
        if (enteredId.equals(user1.getUserId()) && enteredPin.equals(user1.getPin())) {
            currentUser = user1;
        } else if (enteredId.equals(user2.getUserId()) && enteredPin.equals(user2.getPin())) {
            currentUser = user2;
        }

        if (currentUser == null) {
            System.out.println(" Invalid credentials. Exiting...");
            return;
        }

        TransactionHistory history = new TransactionHistory();
        BankOperations ops = new BankOperations(currentUser, history, scanner);

        while (true) {
            System.out.println("\n Choose an option:");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Show Balance");
            System.out.println("6. Quit");

            int choice = scanner.nextInt();
            switch (choice) {
    case 1:
        history.show();
        break;
    case 2:
        ops.withdraw();
        break;
    case 3:
        ops.deposit();
        break;
    case 4:
        ops.transfer(user1 == currentUser ? user2 : user1);
        break;
    case 5:
        ops.showBalance();
        break;
    case 6:
        System.out.println(" Thank you for using the ATM. Goodbye!");
        return;
    default:
        System.out.println(" Invalid option. Try again.");
}
        }
    }
}