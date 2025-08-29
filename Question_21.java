import java.util.*;
public class Question_21 {
    /*Day of the Week (Ternary) 
Scenario: Take an int (1–7) and print the corresponding day of the week using ternary operators. 
Input: 
Enter day number: 3 
Output: 
Day is Wednesday  */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();
        String result = (day == 1) ? "Monday" :
                        (day == 2) ? "Tuesday" :
                        (day == 3) ? "Wednesday" :
                        (day == 4) ? "Thursday" :
                        (day == 5) ? "Friday" :
                        (day == 6) ? "Saturday" :
                        (day == 7) ? "Sunday" : "Invalid day!";

        System.out.println("Day is " + result);

    }
    
}
