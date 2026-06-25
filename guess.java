import java.util.Random;
import java.util.Scanner;

public class guess{
   public static void main(String[] args){
             
      Random rand = new Random();
      int num = rand.nextInt(100);
      
      System.out.println("You have 5 chances to guess the hidden Number");
      Scanner sc = new Scanner(System.in);
     
       int chances = 5;
    while(chances>0){
         System.out.println("enter the guess:");
        int a = sc.nextInt();

       if(a==num){
        System.out.println("Wahh bhai waah!!");
        break;
       }
       else if(a>num){
        System.out.println("Too big");
       }
       else{
        System.out.println("Too small");
       }
       chances--;
    }
    
    if(chances==0){
        System.out.println("GAME OVER");
         System.out.println("Target number is: " + num);
}
    }


}