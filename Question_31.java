import java.util.*;
public class Question_31 {
    /*Greatest of Two Numbers (Ternary) 
Scenario: You want to quickly compare two numbers. Take two numbers as input and print the greatest 
using a ternary operator. 
Input: 
Enter first number: 45 
Enter second number: 30 
Output: 
Greatest number: 45 */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();
        
        int greatest = (num1 > num2) ? num1 : num2;
        System.out.println("Greatest number: " + greatest);
        
    }
    
}
