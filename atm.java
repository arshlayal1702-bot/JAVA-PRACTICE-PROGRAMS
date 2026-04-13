import java.util.Scanner;

public class atm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 999999.99;

        System.out.print("Enter the account number = ");
        int account_number = sc.nextInt();

        if (account_number == 12345678) {
            System.out.print("Enter Password = ");
            int password = sc.nextInt();

            if (password == 12345) {
                char bank;
                do {
                    System.out.println("\n===== ATM MENU =====");
                    System.out.println("Enter 'c' to check the balance");
                    System.out.println("Enter 'w' to withdraw the amount");
                    System.out.println("Enter 'd' to deposit the amount");
                    System.out.println("Enter 'e' to exit the bank");
                    System.out.print("Choose option: ");
                    bank = sc.next().charAt(0);

                    switch (bank) {
                        case 'c':
                            System.out.println("The balance is " + balance);
                            break;

                        case 'w':
                            System.out.print("Enter the Withdraw amount = ");
                            double withdraw = sc.nextDouble();
                            if (withdraw > balance) {
                                System.out.println("Insufficient Balance!");
                                System.out.println("Enter amount " + balance + " or less.");
                            } else {
                                balance -= withdraw;
                                System.out.println("Amount Withdrawn Successfully: " + withdraw);
                                System.out.println("Remaining Balance = " + balance);
                            }
                            break;

                        case 'd':
                            System.out.print("Enter deposit amount = ");
                            double deposit = sc.nextDouble();
                            balance += deposit;
                            System.out.println("Deposit Successful! Total balance = " + balance);
                            break;

                        case 'e':
                            System.out.println("Thank you for using the ATM. Goodbye!");
                            break;

                        default:
                            System.out.println("Invalid option! Please try again.");
                            break;
                    }
                } while (bank != 'e');  // loop until user exits
            } else {
                System.out.println("Incorrect Password!");
            }
        } else {
            System.out.println("Invalid Account Number!");
        }

        sc.close();
    }
}