package atmInterface;

import java.util.Scanner;

public class AtmMachine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount(10000); 
        ATM atm = new ATM(account);

        while (true) {
            System.out.println("\n============================");
            System.out.println("         ATM MACHINE      ");
            System.out.println("============================");
            System.out.println("1️  Withdraw Money");
            System.out.println("2️  Deposit Money");
            System.out.println("3️  Balance Inquiry");
            System.out.println("4️  Exit");
            System.out.println("============================");
            System.out.print(" Choose an option: ");

            if (!sc.hasNextInt()) {
                System.out.println("\n Invalid input! Please enter a number.");
                sc.next(); 
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("\nEnter amount to withdraw: ");
                    if (sc.hasNextInt()) {
                        int withdrawAmount = sc.nextInt();
                        atm.withdraw(withdrawAmount);
                    } else {
                        System.out.println("\n Invalid input! Please enter a number.");
                        sc.next();
                    }
                    break;

                case 2:
                    System.out.print("\nEnter amount to deposit: ");
                    if (sc.hasNextInt()) {
                        int depositAmount = sc.nextInt();
                        atm.deposit(depositAmount);
                    } else {
                        System.out.println("\n Invalid input! Please enter a number.");
                        sc.next();
                    }
                    break;

                case 3:
                    atm.checkBalance();
                    break;

                case 4:
                    System.out.println("\n Transaction session ended. Thank you for using our ATM!");
                    System.exit(0);

                default:
                    System.out.println("\n Invalid choice! Please try again.");
            }
        }
    }
}
