import java.util.*;
public class Question_45{
    /*Sort Three Numbers in Ascending Order 
Scenario: Take three numbers and print them in ascending order. 
 
Input: 
Enter numbers: 45, 12, 78 
 
Output: 
Ascending order: 12, 45, 78 */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        int[] arr = {a, b, c};
        Arrays.sort(arr);

        
        System.out.println("Ascending order: " + arr[0] + ", " + arr[1] + ", " + arr[2]);

    }
}