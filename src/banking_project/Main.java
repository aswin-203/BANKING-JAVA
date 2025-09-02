package banking_project;

import java.util.Scanner;

public class Main {
       static Scanner scan = new Scanner(System.in);


    public static void showBalance(double balance) {

        System.out.println("inr: " + balance);
    }
    public static double deposite(){
        double amount;
        System.out.println("Enter an amount to deposite: ");
        amount = scan.nextDouble();
        if(amount<0){
            System.out.println("amount can't be negeative ");
            return 0;
        }
        else{
        return amount;
        }
    }
    public static double withdraw(double balance){
        System.out.println("enter amount to be withdrawn : ");
       double amount;
       amount = scan.nextDouble();
       if(amount > balance){
        System.out.println("INSUFFICENT BALANCE: ");
        return 0;

       }
       else if(amount < 0) {
        System.out.println("CANT BE NEGEATIVE");
        return 0;
       }
       else {
        return amount;
       }
      
    }
    public static void main(String[] args) {
        //java banking program for beginners

        //Decalre variables
        double balance = 0;
        boolean isRunning = true;
        int choice;
        while(isRunning){
        System.out.println("***********************");
        System.out.println("BANKING PROGRAM ");
        System.out.println("***********************");
        System.out.println("1.show balance");
        System.out.println("2.deposite");
        System.out.println("3.withdraw");
        System.out.println("4.Exit");
        System.out.println("***********************");
        System.out.print("Enter your choice(1-4): ");
        choice  = scan.nextInt();




        switch (choice) {
            case 1:
                showBalance(balance);
                break;
            case 2:
                balance+=deposite();
                break;
            case 3:
               balance -= withdraw(balance);
               break;
            case 4:
                isRunning  = false;
                break;
            
        
            default:
            System.out.println("invaild choice");
                break;
        }
    }
        

        
    }
}
