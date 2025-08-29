import java.util.*;
public class Question_35 {
    /*. Pass/Fail Check (Ternary) 
Scenario: Take marks as input and print Pass or Fail using ternary operator (Pass if >=35). 
Input: 
Enter marks: 28 
Output: 
Fail  */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter marks: ");
        int marks=sc.nextInt();

        String result=(marks >= 35) ? "Pass" : "Fail";
        System.out.println(result);

    }
    
}
