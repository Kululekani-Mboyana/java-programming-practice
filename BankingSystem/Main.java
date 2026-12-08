
public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank();

        // Create customers
        Customer customer1 = new Customer(1, "Khululekani", "0712345678");
        Customer customer2 = new Customer(2, "Mhele", "0723456789");

        // Create bank accounts
        SavingsAccount savings1 = new SavingsAccount(1001, "Khululekani", 2000);
        CurrentAccount current1 = new CurrentAccount(1002, "Khululekani", 1000, 500);
        SavingsAccount savings2 = new SavingsAccount(1003, "Mhele", 3000);

        // Assign accounts to customers
        customer1.addAccount(savings1);
        customer1.addAccount(current1);
        customer2.addAccount(savings2);

        // Add accounts to bank
        bank.addAccount(savings1);
        bank.addAccount(current1);
        bank.addAccount(savings2);

        // Add customers to bank
        bank.addCustomer(customer1);
        bank.addCustomer(customer2);

        System.out.println("===== ALL CUSTOMERS =====");
        bank.displayAllCustomers();

        System.out.println("\n===== ALL BANK ACCOUNTS =====");
        bank.displayAllAccounts();

        System.out.println("\n===== CUSTOMER 1 ACCOUNTS =====");
        bank.displayCustomerAccountDetails(1);

        System.out.println("\n===== DEPOSIT TEST =====");
        bank.depositAcccount(1001, 500);

        System.out.println("\n===== WITHDRAWAL TEST =====");
        bank.withdrawFromAcccount(1002, 1300);

        System.out.println("\n===== UPDATED ACCOUNT DETAILS =====");
        bank.displayAllAccounts();

        System.out.println("\n===== TRANSACTION HISTORY =====");
        bank.displayAccountTransactions(1001);
        bank.displayAccountTransactions(1002);

        System.out.println("\n===== CUSTOMER SEARCH TEST =====");
        Customer foundCustomer = bank.findCustomer(2);

        if (foundCustomer != null) {
            foundCustomer.displayCustomerDetails();
        } else {
            System.out.println("Customer not found.");
        }

        System.out.println("\n===== ACCOUNT SEARCH TEST =====");
        BankAccount foundAccount = bank.findAccount(1003);

        if (foundAccount != null) {
            foundAccount.displayAccountDetails();
        } else {
            System.out.println("Account not found.");
        }

        System.out.println("\n===== TOTALS =====");
        System.out.println("Total customers: 2");
        System.out.println("Total accounts: " + bank.getNumberOfAccounts());
    }
}
