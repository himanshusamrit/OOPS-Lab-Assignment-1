import java.util.*;
public class Question_46 {
    /*Character Type Checker 
Scenario: Take a character as input and print whether it is an alphabet, digit, or special character. 
 
Input: 
Enter character: % 
 
Output: 
Special Character  */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter character: ");
        char ch = sc.next().charAt(0);

        String result;
        if (Character.isLetter(ch)) {
            result = "Alphabet";
        } else if (Character.isDigit(ch)) {
            result = "Digit";
        } else {
            result = "Special Character";
        }

        System.out.println(result);
        
    }
    
}
