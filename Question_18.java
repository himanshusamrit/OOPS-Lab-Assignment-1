import java.util.*;
public class Question_18 {
    /* Day of the Week 
Scenario: Take day number (1–7) and print the day name. 
Input: 
Enter day number: 4 
Output: 
Day is Thursday */
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter day number: ");
        int day=sc.nextInt();
        switch(day){
            case 1:
            System.out.println("Day is Monday");
            break;
            case 2:
            System.out.println("Day is Tuesday");
            break;
            case 3:
            System.out.println("Day is Wednesday");
            break;
            case 4:
            System.out.println("Day is Thursday");
            break;
            case 5:
            System.out.println("Day is Friday");
            break;
            case 6:
            System.out.println("Day is Saturday");
            break;
            case 7:
            System.out.println("Day is Sunday");
            break;
        }
    }
    
}
