import java.util.*;
public class Question_24 {
    /*Grade Using Switch (Ranges) 
Scenario: Take marks (0–100) and print grade using switch-case grouping: 
● 0–24 → F 
● 25–44 → E 
● 45–54 → D 
● 55–69 → C 
● 70–84 → B 
● 85–100 → A 
Input: 
Enter marks: 78 
Output: 
Grade: B */
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();

        String grade;
        switch (marks / 10) {
            case 10: 
            case 9:  
            case 8:  
                grade = "A";
                break;
            case 7:  
                grade = "B";
                break;
            case 6:  
            case 5:  
                
                if (marks >= 55)
                    grade = "C"; 
                else
                    grade = "D"; 
                break;
            case 4:  
            case 3:  
            case 2: 
                if (marks >= 25)
                    grade = "E"; 
                else
                    grade = "F"; 
                break;
            case 1:  
            case 0:  
                grade = "F";
                break;
            default:
                grade = "Invalid marks!";
        }

        System.out.println("Grade: " + grade);

    }
    
}
