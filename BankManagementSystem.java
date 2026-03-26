import java.util.ArrayList;

class BankAccount {
    int accountNumber;
    String name;
    double balance;
    ArrayList<String>transactions =new ArrayList<>();
    BankAccount(int accNo,String name, double balance){
        this.accountNumber=accNo;
        this.name=name;
        this.balance=balance;
        transactions.add("Account created with balance:"+ balance);
    }
    void deposit(double amount){
        balance+=amount;
        transactions.add("Deposited: "+ amount );
    }
    void withdraw(double amount){
        if(amount>balance){
            System.out.println("Insufficient Balance!");
        } else {
            balance-=amount;
            transactions.add("Withdrawn: "+amount );
        }
    }
    void showBalance(){
        System.out.println("Balance: "+balance);
    }
    void showTransactions(){
        for(String t: transactions){
            System.out.println(t);
    }

}}

public class BankManagementSystem {
  
    
}
