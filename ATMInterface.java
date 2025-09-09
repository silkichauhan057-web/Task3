
import java.util.Scanner;

public class ATMInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balance = 5000; // starting balance
        int choice;

        do {
            // ATM Menu
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    // Check balance
                    System.out.println("11 Your current balance is: ₹" + balance);
                    break;

                case 2:
                    // Deposit money
                    System.out.print("Enter amount to deposit: ");
                    double deposit = sc.nextDouble();
                    if (deposit > 0) {
                        balance += deposit;
                        System.out.println(" Successfully deposited ₹" + deposit);
                    } else {
                        System.out.println(" Invalid deposit amount!");
                    }
                    break;

                case 3:
                    // Withdraw money
                    System.out.print("Enter amount to withdraw: ");
                    double withdraw = sc.nextDouble();
                    if (withdraw > 0 && withdraw <= balance) {
                        balance -= withdraw;
                        System.out.println(" Successfully withdrawn ₹" + withdraw);
                    } else if (withdraw > balance) {
                        System.out.println(" Insufficient balance");
                    } else {
                        System.out.println(" Invalid withdrawal amount!");
                    }
                    break;

                case 4:
                    System.out.println(" Thank you for using the ATM!");
                    break;

                default:
                    System.out.println(" Invalid choice! Please try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}