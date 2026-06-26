// Bank Account System (deposit, withdraw, balance)

import java.util.Scanner;
class deposit{
  
    Scanner sc = new Scanner(System.in);
    {
        System.out.println("Enter Balance : ");
    }
    int deposit = sc.nextInt();

    void display(){
        System.out.println("Total Balance is : " + deposit);
    }
}
 class withdraw extends deposit{
    Scanner sc = new Scanner(System.in);
    {
                System.out.println("Enter Withdraw : ");

    }
    int withdraw = sc.nextInt();
    int left = deposit - withdraw; 

    void show(){

        System.out.println("Balance withdraw :" +withdraw);
        System.out.println("Balance left :" +left);
    }

 }

 
public class bank{
    public static void main(String[] args) {
        
        
      withdraw d1 = new withdraw();
      d1.display();
      d1.show();


    }
}
