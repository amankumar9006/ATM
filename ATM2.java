import java.util.Scanner;
public class ATM2 {

    private int balance;
    private int pin;
    private int Account;

    public ATM2(int balance, int pin) {
        this.balance = balance;
        this.pin = pin;
    }


    public void Cashdeposit(int amount) {
        balance += amount;
        System.out.println("Deposited successfully.");
    }

    public void withdraw(int amount) {
        if (balance < amount) {
            System.out.println("Insufficient balance");
            return;
        }
        balance -= amount;
    }


    public int getBalance() {
        return balance;
    }

    public boolean validatePin(int pin) {
        return this.pin == pin;
    }

    public void changePin(int newPin) {
        pin = newPin;
        System.out.println("pin Changed Successfully!");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ATM2 atm2 = new ATM2(1000,1234);
        int choice;

        System.out.print("Enter the pin:");
        int pin = scanner.nextInt();

        while (true) {
            System.out.println("\nWelcome to ATM Management System");
            System.out.println("1. Check Balance");
            System.out.println("2. Cash Deposit");
            System.out.println("3. Cash Withdrawals");
            System.out.println("4. Pin reset");
            System.out.println("5. Accouts Details");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Balance:" + atm2.getBalance());
                    scanner.nextLine();
                    break;
                case 2:
                    System.out.print("Enter Amount:");
                    int amount = scanner.nextInt();
                    atm2.Cashdeposit(amount);
                    break;

                case 3:
                    System.out.print("Enter Amount:");
                    amount = scanner.nextInt();
                    atm2.withdraw(amount);
                    break;
                case 4:
                    System.out.print("Enter New Pin:");
                    int newPin = scanner.nextInt();
                    atm2.changePin(newPin);
                    break;

                case 5:
                    System.out.println("Thank You for using ATM! ");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }
}