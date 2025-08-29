import java.util.*;
public class Question_48 {
    /* Grade with Plus/Minus 
Scenario: Take marks and print grade with plus/minus (e.g., 85 → A, 78 → A−). 
Input: 
Enter marks: 78 
Output: 
Grade: A− */
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        String grade;

        if (marks >= 90) {
            grade = "A+";
        } else if (marks >= 80) {
            grade = (marks >= 85) ? "A" : "A−";
        } else if (marks >= 70) {
            grade = (marks >= 75) ? "B" : "B−";
        } else if (marks >= 60) {
            grade = (marks >= 65) ? "C" : "C−";
        } else if (marks >= 50) {
            grade = (marks >= 55) ? "D" : "D−";
        } else {
            grade = "F";
        }

        
        System.out.println("Grade: " + grade);
        
    }
}
