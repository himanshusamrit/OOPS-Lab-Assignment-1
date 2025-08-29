import java.util.*;
public class Question_33 {
    /* Even or Odd (Ternary) 
Scenario: Take a number and check if it is even or odd using ternary operator. 
Input: 
Enter a number: 17 
Output: 
Number is Odd  */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num=sc.nextInt();

        String result=(num %2== 0) ? "Even" : "Odd"; 
        System.out.println("Number is "+result);

    }
    
}
