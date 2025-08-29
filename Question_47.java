import java.util.*;
public class Question_47 {
    /* Even/Odd Status of Two Numbers 
Scenario: Take two numbers and print if both are even, both odd, or mixed. 
Input: 
Enter first number: 12 
Enter second number: 17 
Output: 
Numbers are mixed (one even, one odd) */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        String result;
        if (num1 % 2 == 0 && num2 % 2 == 0) {
            result = "Both numbers are even";
        } else if (num1 % 2 != 0 && num2 % 2 != 0) {
            result = "Both numbers are odd";
        } else {
            result = "Numbers are mixed (one even, one odd)";
        }

        System.out.println(result);
        
    }
    
}
