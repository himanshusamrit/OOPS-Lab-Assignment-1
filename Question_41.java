import java.util.*;
public class Question_41 {
    /*Check Armstrong Number (3-Digit) 
Scenario: Take a 3-digit number and check if it is an Armstrong number (sum of cubes of digits = 
number). 
Input: 
Enter number: 153 
Output: 
153 is an Armstrong number  */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a 3-digit number: ");
        int num = sc.nextInt();

        int original = num;
        int sum = 0;

        
        while (num > 0) {
            int digit = num % 10;
            sum += digit * digit * digit;
            num /= 10;
        }

        
        if (sum == original) {
            System.out.println(original + " is an Armstrong number");
        } else {
            System.out.println(original + " is NOT an Armstrong number");
        }

    }
    
}
