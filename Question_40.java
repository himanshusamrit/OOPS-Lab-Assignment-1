import java.util.*;
public class Question_40 {
    /*Discount on Purchase (Ternary) 
Scenario: A shop gives 10% discount if purchase amount > 1000. Take purchase amount and print total 
cost using ternary. 
Input: 
Enter purchase amount: 1200 
Output: 
Total cost after discount: 1080  */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter purchase amount: ");
        double amount = sc.nextDouble();

        double totalCost = (amount > 1000) ? (amount - amount * 0.10) : amount;
        System.out.println("Total cost after discount: " + totalCost);

    }
    
}
