import java.util.*;
public class Question_30 {
    /*Menu-Based Simple Arithmetic Operations 
Scenario: Implement a menu-based program that asks user to select operation (Addition, Subtraction, 
Multiplication, Division) and prints result. 
Input: 
Select operation (1-Addition, 2-Subtraction): 1 
Enter first number: 20 
Enter second number: 30 
Output: 
Result: 50 */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Select operation:");
        System.out.println("1 - Addition");
        System.out.println("2 - Subtraction");
        System.out.println("3 - Multiplication");
        System.out.println("4 - Division");

        System.out.print("Enter your choice (1-4): ");
        int choice = sc.nextInt();


        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();
        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        double result = 0;
        boolean valid = true;

        
        switch (choice) {
            case 1:
                result = num1 + num2;
                break;
            case 2:
                result = num1 - num2;
                break;
            case 3:
                result = num1 * num2;
                break;
            case 4:
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                    valid = false;
                }
                break;
            default:
                System.out.println("Invalid choice!");
                valid = false;
        }


        if (valid) {
            System.out.println("Result: " + result);
        }

        
    }
    
}
