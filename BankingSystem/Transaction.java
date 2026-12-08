import java.time.LocalDateTime;

public class Transaction {

    private  int transactionID;
    private  String  transactionType;
    private double amount;
    private LocalDateTime date;


    public Transaction(int transactionID, String transactionType, double amount, LocalDateTime date) {
        this.transactionID = transactionID;
        this.transactionType = transactionType;
        this.amount = amount;
        this.date = date;
    }

    public int getTransactionID() {
        return transactionID;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void displayTransaction(){

        System.out.println("TransactionID: "+transactionID+" TransactionType: "+transactionType+amount+ " Date: "+date);
    }
}
