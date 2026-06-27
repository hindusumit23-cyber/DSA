//Fun Game 

import java.util.Scanner;
import java.util.Random;

public class game {
    static class total{
        int balance = 1000;
          void total(){
            System.out.println("Balance : " + balance);
          }
    }


    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Hello " + name + " Welcome to the game !!");
        System.out.println("Play with friend for Competition");
        total t = new total();
        t.total();
        System.out.println("You have to play 3 Rounds. ");
        System.out.println("=================================================================== ");
        System.out.println("Round 1 Starting .....");
        System.out.println("===================================================================");
         t.total();
        System.out.println("Choose any one (save/invest/gamble): ");
        String choice = sc.nextLine();
        if(choice.equals("save")){
            System.out.println("You have chosen to Save. Your balance will increase by 100");
           t.balance = t.balance + 100;
            System.out.println("Your new balance is: " + t.balance );
         }
         else if(choice.equals("invest")){
             Random rand = new Random();
             int random =  rand.nextInt(2);
             if(random == 1){
                 System.out.println("You Earned. Your balance will increase by 200");
                 t.balance = t.balance + 200;
                 System.out.println("Your new balance is: " + t.balance );
             }
             else{
                 System.out.println("You Lost . Your balance will decrease by 200");
                 t.balance = t.balance - 200;

                 System.out.println("Your new balance is: " + t.balance);
             }

         }
         else if(choice.equals("gamble")){
            Random rand = new Random();
            int random = rand.nextInt(2);
            if(random == 1){
                System.out.println("You Earned. Your balance will is thrice");
                 t.balance = t.balance*3;

                System.out.println("Your new balance is: " + t.balance );
                
            }
            else{
                System.out.println("You Lost . Your balance is zero");
                 t.balance = 0;

                System.out.println("Your new balance is: " + t.balance );
                                System.out.println("You can still earn.");

                
            }
         }
         else{
            System.out.println("Invalid choice. Please choose Save, Invest, or Gamble.");
         }
         
    
    System.out.println("===================================================================");
    System.out.println("Round 2 Starting .....");
    System.out.println("===================================================================");
    t.total();
     System.out.println("Choose any one (save/invest/gamble): ");
        choice = sc.nextLine();
        if(choice.equals("save")){
            System.out.println("You have chosen to Save. Your balance will increase by 100");
           t.balance = t.balance + 100;
            System.out.println("Your new balance is: " + t.balance );
         }
         else if(choice.equals("invest")){
             Random rand = new Random();
             int random =  rand.nextInt(2);
             if(random == 1){
                 System.out.println("You Earned. Your balance will increase by 200");
                 t.balance = t.balance + 200;
                 System.out.println("Your new balance is: " + t.balance );
             }
             else{
                 System.out.println("You Lost . Your balance will decrease by 200");
                 t.balance = t.balance - 200;

                 System.out.println("Your new balance is: " + t.balance);
             }

         }
         else if(choice.equals("gamble")){
            Random rand = new Random();
            int random = rand.nextInt(2);
            if(random == 1){
                System.out.println("You Earned. Your balance will is thrice");
                 t.balance = t.balance*3;

                System.out.println("Your new balance is: " + t.balance );
            }
            else{
                System.out.println("You Lost . Your balance is zero ");
                 t.balance = 0;

                System.out.println("Your new balance is: " + t.balance );
                System.out.println("You can still earn.");
                
            }
         }
         else{
            System.out.println("Invalid choice. Please choose Save, Invest, or Gamble.");
         }
         
    
     
    System.out.println("===================================================================");
    System.out.println("Round 3 Starting .....");
    System.out.println("===================================================================");
    t.total();
     System.out.println("Choose any one (save/invest/gamble): ");
        choice = sc.nextLine();
        if(choice.equals("save")){
            System.out.println("You have chosen to Save. Your balance will increase by 100");
           t.balance = t.balance + 100;
            System.out.println("Your new balance is: " + t.balance );
         }
         else if(choice.equals("invest")){
             Random rand = new Random();
             int random =  rand.nextInt(2);
             if(random == 1){
                 System.out.println("You Earned. Your balance will increase by 200");
                 t.balance = t.balance + 200;
                 System.out.println("Your new balance is: " + t.balance );
             }
             else{
                 System.out.println("You Lost . Your balance will decrease by 200");
                 t.balance = t.balance - 200;

                 System.out.println("Your new balance is: " + t.balance);
             }

         }
         else if(choice.equals("gamble")){
            Random rand = new Random();
            int random = rand.nextInt(2);
            if(random == 1){
                System.out.println("You Earned. Your balance will is thrice");
                 t.balance = t.balance*3;

                System.out.println("Your new balance is: " + t.balance );
            }
            else{
                System.out.println("You Lost . Your balance is zero ");
                 t.balance = 0;

                System.out.println("Your new balance is: " + t.balance );
                
            }
         }
         else{
            System.out.println("Invalid choice. Please choose Save, Invest, or Gamble.");
         }
         
             System.out.println("Final Balance is : " + t.balance);
             
             if(t.balance >= 500){
                System.out.println("You Win !!!!!!!!");
             }
            else{
                System.out.println("Ohh Looser.");
                
            }
            
             }
    
    
}