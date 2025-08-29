import java.util.*;
public class Question_8 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
         System.out.print("Enter total purchase amount: ");
        double amount = sc.nextDouble();

        double finalCost = amount;

        if (amount > 1000) {
            finalCost = amount - (amount * 0.10);
        }

        System.out.println("Final cost after discount: " + finalCost);

    }
    
}
