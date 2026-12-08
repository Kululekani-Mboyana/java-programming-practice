import java.time.LocalDateTime;
import java.util.ArrayList;

public class SavingsAccount extends BankAccount{

    public SavingsAccount(int accNum, String name, double balance){

        super(accNum, name, balance, "Savings");
    }

    @Override
    public void withdraw(double amount) {


        if(amount <= 0){

            System.out.println("Withdrawal amount must be greater than R0");
            return;
        }

        if(amount > getBalance()){

            System.out.println("Insufficient funds.");
            return;
        }

        setBalance(getBalance()-amount);

        Transaction transaction = new Transaction(1,"Withdrawal",amount, LocalDateTime.now());

        addTransaction(transaction);
    }

}
