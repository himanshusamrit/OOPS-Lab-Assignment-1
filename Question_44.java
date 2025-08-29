import java.util.*;
public class Question_44 {
    /*Reverse 4-Digit Number and Palindrome Check 
Scenario: Take a 4-digit number, reverse it, and check if it is a palindrome. 
 
Input: 
Enter 4-digit number: 1221 
 
Output: 
Reversed number: 1221 
Palindrome: Yes  */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 4-digit number: ");
        int num = sc.nextInt();

        int original = num;
        int reversed = 0;

        
        while (num > 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }

        System.out.println("Reversed number: " + reversed);

        if (original == reversed) {
            System.out.println("Palindrome: Yes");
        } else {
            System.out.println("Palindrome: No");
        }


    }
    
}
