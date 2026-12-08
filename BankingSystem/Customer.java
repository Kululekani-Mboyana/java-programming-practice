import java.util.ArrayList;

public class Customer {

    private int customerID;
    private String name;
    private String phoneNum;
    private ArrayList<BankAccount> accounts;

    public Customer(int customerID, String name, String phoneNum) {
        this.customerID = customerID;
        this.name = name;
        this.phoneNum = phoneNum;
        accounts = new ArrayList<>();
    }

    public int getCustomerID() {
        return customerID;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public void addAccount(BankAccount account){

        accounts.add(account);

    }
    public void displayAccounts(){

        if(accounts.isEmpty()){

            return;
        }

        for(int x = 0; x < accounts.size();x++){

            accounts.get(x).displayAccountDetails();
        }
    }
    public void displayCustomerDetails(){

        System.out.println("CustomerID: "+getCustomerID());
        System.out.println("Customer Name: "+getName());
        System.out.println("Customer phone number: "+getPhoneNum());
        System.out.println("Number of accounts belonging to holder:"+accounts.size());
    }
    public BankAccount findAccount(int accNum){

        for(int x = 0;x < accounts.size();x++){

            if(accNum == accounts.get(x).getAccNum()){

                return accounts.get(x);
            }
        }

        return null;
    }


}
