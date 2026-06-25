import java.util.Scanner;

public class palindrome{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the word : ");
        String word = sc.nextLine();
         
        String rev = new StringBuilder(word).reverse().toString();
       
        if(word.equals(rev)){
            System.out.println("Yes, it is palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
    }
}