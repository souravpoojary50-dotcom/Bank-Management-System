import java.util.ArrayList;
import java.util.Scanner;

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
  static ArrayList<BankAccount> accounts=new ArrayList<>();
  public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    while (true) {
        System.out.println("\n===== BANK SYSTEM =====");
        System.out.println("1.Create Account");
        System.out.println("2.Deposit");
        System.out.println("3.Withdraw");
        System.out.println("4.Check Balance");
        System.out.println("5.Transaction History");
        System.out.println("6.Exit");
        System.out.println("Enter Choice:");
        int choice=sc.nextInt();
        
    }
  }
    
}
