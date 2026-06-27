// Array Stats Calculator
// Find Maximum
// Find Minimum
// Find Sum
// Find Average


import java.util.Scanner;
public class stats {
    
    static int sum(int[] sum_of_numbers){
        int plus = 0 ; 
        for (int i = 0; i < 10; i++) {
            plus = plus + sum_of_numbers[i];
        }
        return plus ;
    }
    static int maximum( int[] max_of_numbers){
       int max= max_of_numbers[0];
            for (int i = 0; i < 10; i++) {
                if(max_of_numbers[i]>max){
                        max = max_of_numbers[i];
                }
            }
                      return max;

    }
    static int minimum(int[] min_of_numbers){
        int min = min_of_numbers[0];
        for (int i = 0; i < 10; i++) {
            if(min_of_numbers[i]<min){
                min = min_of_numbers[i];
            }   
        }
        return min;
    }


  
  static int average
    public static void main(String[] args) {
        int set_of_numbers[] = new int[10];
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter 10 numbers on which u wanna find max , min  , avg and sum  "); 
       
         for (int i = 0; i < 10; i++) {
       
            int n = sc.nextInt();
            set_of_numbers[i]=n;
        }
        System.out.println("Sum of Array is :" + sum(set_of_numbers));
        System.out.println("Maximum number is : " + maximum(set_of_numbers));
        System.out.println("Minimim number is : " + minimum(set_of_numbers)); 
        
    }
}

