
import java.util.Scanner;

public class BankingManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AccountDAO accountDAO = new AccountDAO();
        TransactionDAO transactionDAO = new TransactionDAO();

        int choice = 0;

        System.out.println("===== WELCOME TO BANK MANAGEMENT SYSTEM =====");

        do {
            System.out.println("\n1. Create Account");
            System.out.println("2. View All Accounts");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter Account Holder Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Account Number: ");
                        String number = sc.nextLine();

                        accountDAO.createAccount(name, number);
                        break;

                    case 2:
                        accountDAO.viewAccounts();
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        number = sc.nextLine();

                        System.out.print("Enter Deposit Amount: ");
                        double deposit = Double.parseDouble(sc.nextLine());

                        if (deposit > 0) {
                            boolean success =
                                accountDAO.depositMoney(number, deposit);

                            if (success) {
                                transactionDAO.addTransaction(
                                    number, "Deposit", deposit);
                            }
                        } else {
                            System.out.println("Enter a positive amount!");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Account Number: ");
                        number = sc.nextLine();

                        System.out.print("Enter Withdrawal Amount: ");
                        double withdraw = Double.parseDouble(sc.nextLine());

                        if (withdraw > 0) {
                            boolean success =
                                accountDAO.withdrawMoney(number, withdraw);

                            if (success) {
                                transactionDAO.addTransaction(
                                    number, "Withdrawal", withdraw);
                            }
                        } else {
                            System.out.println("Enter a positive amount!");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Account Number: ");
                        number = sc.nextLine();

                        accountDAO.checkBalance(number);
                        break;

                    case 6:
                        System.out.print("Enter Account Number: ");
                        number = sc.nextLine();

                        transactionDAO.viewTransactions(number);
                        break;

                    case 7:
                        System.out.println(
                            "Thank you for using our Banking System!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }

        } while (choice != 7);

        sc.close();
    }
}
