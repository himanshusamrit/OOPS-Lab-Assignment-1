import java.util.*;
public class Question_43 {
    /*Sum of Digits of a Number 
Scenario: Take a number as input and print the sum of its digits. 
 
Input: 
Enter number: 482 
 
Output: 
Sum of digits: 14  */
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();

        int sum = 0;
        int temp = num;

        while (temp > 0) {
            int digit = temp % 10; 
            sum += digit;
            temp /= 10;
        }

        System.out.println("Sum of digits: " + sum);

    }
}
