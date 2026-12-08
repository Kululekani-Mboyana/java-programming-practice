import java.util.ArrayList;

public class Bank {

    private ArrayList<BankAccount> bankAccounts;
    private ArrayList<Customer> customerList;
    private BankAccount accounts;

    public Bank() {

        bankAccounts = new ArrayList<>();
        customerList = new ArrayList<>();

    }
    public void addAccount(BankAccount account){

        bankAccounts.add(account);
    }
    public BankAccount findAccount(int accNum){

        if(bankAccounts.isEmpty()){

            return null;
        }



        for(int x = 0; x < bankAccounts.size();x++){

            if(accNum == bankAccounts.get(x).getAccNum()){

                return bankAccounts.get(x);

            }
        }

        return null;

    }
    public void displayAllAccounts(){

        if(bankAccounts.isEmpty()){

            System.out.println("No accounts available.");
            return;
        }

        for(int x = 0; x < bankAccounts.size();x++){

            bankAccounts.get(x).displayAccountDetails();
        }
    }
    public int getNumberOfAccounts(){

        return bankAccounts.size();

    }
    public void removeAccount(int number){

        if(bankAccounts.isEmpty()){

            System.out.println("No accounts available");
            return;
        }

        BankAccount account = findAccount(number);

        if(account == null){

            System.out.println("Account not found");
            return;
        }

        bankAccounts.remove(account);
        System.out.println("Deleted.");
    }
    public void depositAcccount(int accNum, double amount){


        if(bankAccounts.isEmpty()){

            System.out.println("No accounts available");
            return;
        }

        BankAccount account = findAccount(accNum);

        if(account == null){

            System.out.println("Account not found,");
            return;
        }

        account.deposit(amount);


    }
    public void withdrawFromAcccount(int accNum, double amount){


        if(bankAccounts.isEmpty()){

            System.out.println("No accounts available");
            return;
        }

        BankAccount account = findAccount(accNum);

        if(account == null){

            System.out.println("Account not found,");
            return;
        }

        account.withdraw(amount);


    }
    public void displayAccountTransactions(int accNum){

        if(bankAccounts.isEmpty()){

            System.out.println("No accounts available");
            return;
        }

        BankAccount account = findAccount(accNum);

        if(account == null){

            System.out.println("Account not found,");
            return;
        }

        account.displayTransactionHistory();
    }
    public void addCustomer(Customer customer){

        customerList.add(customer);

    }
    public Customer findCustomer(int customerID){

        for(int x = 0; x < customerList.size();x++){

            if(customerID == customerList.get(x).getCustomerID()){

                return customerList.get(x);
            }
        }
        return null;

    }
    public void displayAllCustomers(){

        if(customerList.isEmpty()){

            System.out.println("No customers");
            return;
        }
        for(int x = 0; x < customerList.size();x++){

            customerList.get(x).displayCustomerDetails();
        }
    }
    public void displayCustomerAccountDetails(int customerID){

        if(customerList.isEmpty()){

            System.out.println("No customers");
            return;
        }
        Customer customer = findCustomer(customerID);

        if(customer == null){

            System.out.println("Customer not found.");
            return;
        }

        customer.displayAccounts();

    }


}
