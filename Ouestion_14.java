import java.util.*;
public class Ouestion_14 {
    /*  Reverse a 4-Digit Number 
Scenario: Take a 4-digit number and print its reverse.  
Input: 
Enter 4-digit number: 1234 
Output: 
Reversed number: 4321 */
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 4-digit number: ");
        int num=sc.nextInt();

        int reverse=0, rem;
        while(num!=0){
            rem=num%10;
            reverse=reverse*10+rem;
            num/=10;
        }
        System.out.println("Reversed number: "+reverse);
    }
    
}
