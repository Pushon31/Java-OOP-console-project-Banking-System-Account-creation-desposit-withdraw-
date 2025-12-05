
import java.io.Serializable;

public class Accounts implements Serializable {

    private int id ;
    private String name;
    private double balance;

    public Accounts(int id, String name, double balance) {
        this.balance = balance;
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Accounts [id=" + id + ", name=" + name + ", balance=" + balance + "]";
    }

    //Create method for deposit

    public boolean deposit (double amount){

        if (amount >0){
            balance+=amount;
            System.out.println("Successfully deposited.New balance : "+balance);
            return true ;
        }
       else{
        System.out.println("Invalid deposit amount.");
        return false;
       }
       
        
    }

        //Create method for withdraw

     public boolean withdraw (double amount){

        if (amount >0 && amount <=balance){
            balance-=amount;
            System.out.println("Successfully withdrawn.New balance : "+balance);
            return true ;
        }
       else{
        System.out.println("Insufficient balance.");
        return false;
       }
       
        
    }

    //Create method for display acc

    public void displayBalance (){

        System.out.println("Account Number : " + id);
        System.out.println("Name : " + name);
        System.out.println("Balance : " + balance);
    }




  
    
}
