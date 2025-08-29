import java.util.*;
public class Question_15 {
    /* Lucky Number Check 
Scenario: A 4-digit number ABCD is lucky if A+B = C+D. Check if a number is lucky. 
Input: 
Enter 4-digit number: 3521 
Output: 
Not a lucky number 
C */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 4-digit number: ");
        int number = sc.nextInt();

        if (number < 1000 || number > 9999) {
            System.out.println("Please enter a valid 4-digit number.");
        } else {
           
            int A = number / 1000;          
            int B = (number / 100) % 10;    
            int C = (number / 10) % 10;     
            int D = number % 10;            

            if ((A + B) == (C + D)) {
                System.out.println("Lucky number");
            } else {
                System.out.println("Not a lucky number");
            }
        }

    }
    
}
