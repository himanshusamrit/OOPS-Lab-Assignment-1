import java.util.*;
public class Question_38 {
    /*Vowel or Consonant (Ternary) 
Scenario: Take a character and check if it is a vowel or consonant using ternary operator. 
Input: 
Enter character: i 
Output: 
Vowel  */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter character: ");
        char ch = sc.next().toLowerCase().charAt(0);


        String result = (ch >= 'a' && ch <= 'z')
                        ? ((ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                            ? "Vowel"
                            : "Consonant")
                        : "Not an alphabet";

        
        System.out.println(result);

    }
    
}
