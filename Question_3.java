import java.util.*;
public class Question_3 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter transaction amount: ");
        long amount=sc.nextLong();

        if(amount>0){
            System.out.println("deposit transaction.");
        }
        else if(amount<0){
            System.out.println("Withdrawal transaction.");
        }
        else{
            System.out.println("Equal");
        }
    }
    
}
