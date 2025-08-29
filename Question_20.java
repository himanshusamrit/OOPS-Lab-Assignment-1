import java.util.*;
public class Question_20 {
    /*Basic Calculator Using If-Else 
Scenario: Create a calculator that takes two numbers and an operator (+, -, *, /) and prints result using 
nested if-else. 
Input: 
Enter first number: 10 
Enter second number: 5 
Enter operator: *
Output: 
Result: 50
 */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        double result = 0;

       
        if (operator == '+') {
            result = num1 + num2;
        } else if (operator == '-') {
            result = num1 - num2;
        } else if (operator == '*') {
            result = num1 * num2;
        } else if (operator == '/') {
            if (num2 != 0) {
                result = num1 / num2;
            } else {
                System.out.println("Error! Division by zero.");
                return;
            }
        } else {
            System.out.println("Invalid operator!");
            return;
        }

        System.out.println("Result: " + result);

    }
    
}
