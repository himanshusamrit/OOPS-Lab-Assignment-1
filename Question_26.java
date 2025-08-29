import java.util.*;
public class Question_26 {
    /* Season Based on Month 
Scenario: Print season based on month number: 
● Dec–Feb → Winter 
● Mar–May → Summer 
● Jun–Aug → Monsoon 
● Sep–Nov → Autumn 
Input: 
Enter month number: 12 
Output: 
Season is Winter  */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter month number (1-12): ");
        int month = sc.nextInt();

        String season;

        switch (month) {
            case 12: case 1: case 2:
                season = "Winter";
                break;
            case 3: case 4: case 5:
                season = "Summer";
                break;
            case 6: case 7: case 8:
                season = "Monsoon";
                break;
            case 9: case 10: case 11:
                season = "Autumn";
                break;
            default:
                season = "Invalid month!";
        }

        System.out.println("Season is " + season);

    }
    
}
