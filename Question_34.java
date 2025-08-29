import java.util.*;
public class Question_34 {
    /*Voting Eligibility (Ternary) 
Scenario: Ask user age and print “Eligible” or “Not Eligible” to vote using ternary operator. 
Input: 
Enter age: 20 
Output: 
Eligible to vote */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter age: ");
        int age=sc.nextInt();

        String result=(age >=18 ) ? "Eligible to vote" : "Not Eligible";
        System.out.println(result);

    }
    
}
