import java.time.LocalDateTime;
import java.util.ArrayList;

public class CurrentAccount extends BankAccount {

    private double overdraftLimit;

    public CurrentAccount(int accNum, String name, double balance,double overdraftLimit) {

        super(accNum,name,balance,"Current");
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {


        if(amount <= 0){

            System.out.println("Withdrawal amount must be greater than R0");
            return;
        }

        double maxWithdrawal = getBalance() + overdraftLimit;

        if(amount > maxWithdrawal){

            System.out.println("Insufficient funds.");
            return;
        }

        setBalance(getBalance()-amount);

        Transaction transaction = new Transaction(1,"Withdrawal",amount, LocalDateTime.now());

        addTransaction(transaction);


    }
}
