
import java.util.Scanner;

class ATM {

    float balance = 0;
    final int PIN = 5644;
    Scanner sc = new Scanner(System.in);

    public void checkPin() {
        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin == PIN) {
            menu();
        } else {
            System.out.println("Invalid PIN!");
        }
    }

    public void menu() {

        while (true) {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    checkBalance();
                    break;

                case 2:
                    depositMoney();
                    break;

                case 3:
                    withdrawMoney();
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM.");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    public void depositMoney() {

        System.out.print("Enter amount to deposit: ₹");
        float amount = sc.nextFloat();

        balance += amount;

        System.out.println("Money deposited successfully.");
        System.out.println("Current Balance: ₹" + balance);
    }

    public void withdrawMoney() {

        System.out.print("Enter amount to withdraw: ₹");
        float amount = sc.nextFloat();

        if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance -= amount;
            System.out.println("Please collect your cash.");
            System.out.println("Remaining Balance: ₹" + balance);
        }
    }
}

public class ATMMACHINE {

    public static void main(String[] args) {

        ATM obj = new ATM();
        obj.checkPin();
    }
}