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
        switch (choice) {
            case 1:
                System.out.println("Enter Account Number:");
                int accNo= sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Name:");
                String name=sc.nextLine();
                System.out.print("Enter Initial Balance: ");
                double balance=sc.nextDouble();
                accounts.add(new BankAccount(accNo, name, balance));
                System.out.println("Account Created!");
                break;
            case 2:
                System.out.println("Enter Account Number: ");    
                int accDep=sc.nextInt();
                for(BankAccount acc: accounts){
                    if(acc.accountNumber==accDep){
                        System.out.println("Enter Amount: ");
                        double amt=sc.nextDouble();
                        acc.deposit(amt);
                        System.out.println("Deposited Successfully");
                    }
                }
                break;
            case 3:
                System.out.println("Enter Account Number: ");           
                int accWith=sc.nextInt();
                for(BankAccount acc: accounts){
                    if(acc.accountNumber==accWith){
                        System.out.println("Enter Amount: ");
                        double amt=sc.nextDouble();
                        acc.withdraw(amt);
                    }
                }
                break;
            case 4:
                System.out.println("Enter Account Number: ");    
                int accBal=sc.nextInt();
                for(BankAccount acc: accounts){
                    if(acc.accountNumber==accBal){
                        
                    }
                }
            default:
                break;
        }
        
    }
  }
    
}
