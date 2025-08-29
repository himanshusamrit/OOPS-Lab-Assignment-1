import java.util.*;
public class Question_29{
    /*Day Type Selection 
Scenario: Take user input for day type (1–Workday, 2–Weekend) and print working status. 
Input: 
Enter day type (1–Workday, 2–Weekend): 2 
Output: 
It’s weekend. No work today.  */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter day type (1–Workday, 2–Weekend): ");
        int dayType = sc.nextInt();

        
        if (dayType == 1) {
            System.out.println("It’s a workday. Time to work!");
        } else if (dayType == 2) {
            System.out.println("It’s weekend. No work today.");
        } else {
            System.out.println("Invalid input. Please enter 1 for Workday or 2 for Weekend.");
        }
    }
}