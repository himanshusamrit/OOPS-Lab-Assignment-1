import java.util.*;
public class Question_16 {
    /*  Vowel or Consonant Checker 
Scenario: Take a character input and print whether it is a vowel or consonant. Print error for invalid 
input. 
Input: 
Enter a character: e 
Output: 
Vowel */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a character: ");
        String input = sc.nextLine();

        
        if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
            System.out.println("Error: Invalid input.");
        } else {
            char ch = Character.toLowerCase(input.charAt(0));

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println("Vowel");
            } else {
                System.out.println("Consonant");
            }
        }

    }
    
}
