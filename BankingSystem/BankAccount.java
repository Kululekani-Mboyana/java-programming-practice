import java.time.LocalDateTime;
import java.util.ArrayList;

public abstract class BankAccount {

    private int accNum;
    private String name;
    private double balance;
    private String type;
    private ArrayList<Transaction>transactionsList;

    public BankAccount(int accNum, String name, double balance, String type) {
        this.accNum = accNum;
        this.name = name;
        this.balance = balance;
        this.type = type;
        transactionsList = new ArrayList<>();
    }
    public void addTransaction(Transaction transaction){

        transactionsList.add(transaction);
    }
    public void displayTransactionHistory(){

        int size = transactionsList.size();

        for(int x = 0; x < size;x++){

            transactionsList.get(x).displayTransaction();
        }
    }
    public void deposit(double amount){

        if(amount <= 0){

            System.out.println("Invalid amount, deposit must be above R0");
            return;
        }


        Transaction transaction = new Transaction(1,"Deposit",amount, LocalDateTime.now());

        balance = balance + amount;

        addTransaction(transaction);
    }
    public abstract void withdraw(double amount);



    public int getAccNum() {
        return accNum;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }
    public void displayAccountDetails(){

        System.out.println("AccountNumber: "+accNum);
        System.out.println("Name: "+name);
        System.out.println("Balance: "+balance);
        System.out.println("Type: "+type);
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
