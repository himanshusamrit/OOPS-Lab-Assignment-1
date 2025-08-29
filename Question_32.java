import java.util.*;
public class Question_32 {
    /*Positive, Negative, or Zero (Ternary) 
Scenario: Take a number and determine if it is positive, negative, or zero using ternary operator. 
Input: 
Enter a number: -12 
Output: 
Number is Negative */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n=sc.nextInt();

        String result= (n > 0) ? "Positive" : (n < 0) ? "Negative" : "zero";
        System.out.println("Number is "+result);
    }
    
}
