
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BankingSystem {

    private static Map<Integer, Accounts> accountsMap = new HashMap<>();
    public static final String FILE_NAME = "accounts.bat";


    public static void main(String[] args) {
        //Data file theke read kore agei niye ashtesi
        loadAccounts();
        

       

        //User er theke input nibo

        Scanner sc = new Scanner(System.in);
        
        int choice;

      do { 
        System.out.println("Bank Menu.");
        System.out.println("1.Create Account");
        System.out.println("2.Check Balance");
        System.out.println("3.Deposit.");
        System.out.println("4.Withdraw.");
        System.out.print("Choose :");
        choice = sc.nextInt();

        switch (choice) {
            case 1: 
            createAccount(sc);
                
                break;
            case 2 : 
            ShowMoney(sc);

            case 3 :
            DepositMoney(sc);

            case 4 : 
            WithdrawMoney(sc);

            case 5 :
            saveAccounts();
    
            
            default:
                System.out.println("Wrong choice");
        }

          
      } while (choice!=5);

      saveAccounts();


      


        
    }
    


    //Account creation method

    private static void createAccount (Scanner sc){

        System.out.println("Enter id : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Name : ");
        String name = sc.nextLine();

        System.out.println("Enter initial balance : ");
        double balance = sc.nextDouble();

        if (accountsMap.containsKey(id)){
            System.out.println("Account already exist.");

        }
        else {
            accountsMap.put(id, new Accounts(id,name ,balance));
              System.out.println(" Account created successfully.");
        }


    }


 

    //Deposit Method from database

    private static void DepositMoney (Scanner sc){
        System.out.println("Enter id : ");
        int id = sc.nextInt();

        System.out.println("Enter Deposit Money : ");

        double amt = sc.nextDouble();

        Accounts acc = accountsMap.get(id);

        if (acc != null){

            acc.deposit(amt);
        } else {
            System.out.println("Account  not found.");
        }

    }



    
    //Withdraw Method from database

    private static void WithdrawMoney (Scanner sc){
        System.out.println("Enter id : ");
        int id = sc.nextInt();

        System.out.println("Enter Withdrawl Money : ");

        double amt = sc.nextDouble();

        Accounts acc = accountsMap.get(id);

        if (acc != null){

            acc.withdraw(amt);
        } else {
            System.out.println("Account  not found.");
        }

    }


    //Method for displaying amount from base

    
    private static void ShowMoney (Scanner sc){
        System.out.println("Enter id : ");
        int id = sc.nextInt();

        Accounts acc = accountsMap.get(id);

        if (acc != null){

            acc.displayBalance();
        } else {
            System.out.println("Account  not found.");
        }

    }


    //method for saving data in the file/database

    private static void saveAccounts (){
        try {

            ObjectOutputStream save = new ObjectOutputStream(new FileOutputStream(FILE_NAME) );

            save.writeObject(accountsMap);

            System.out.println("Accounts saved to file.Good bye.");
            
        } catch (Exception e) {

            System.out.println("Error in saving datas " + e.getMessage());
        }

    }


    //Load accounts from database (database theke data gulo read kora)
    private static void loadAccounts (){
        try {
                ObjectInputStream load = new ObjectInputStream(new FileInputStream(FILE_NAME));

            accountsMap =(Map<Integer,Accounts>) load.readObject();

            System.out.println("Loaded accounts from file");
            
        }catch(FileNotFoundException e)
        {
            System.out.println("File not found.");

        } 
        
        
        catch (Exception e) {

            System.out.println("Error in loading datas " + e.getMessage());

        }



    }




    
}
