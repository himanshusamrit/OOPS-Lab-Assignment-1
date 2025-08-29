import java.util.*;
public class Question_13 {
    /* Exam Eligibility with Medical Cause 
Scenario: A student’s attendance is low but may have medical cause. Take classes held, attended, and 
medical cause (Y/N) as input and decide if the student can sit in exam. 
Input: 
Classes held: 100 
Classes attended: 60 
Medical cause (Y/N): Y 
Output: 
Student is allowed to sit for the exam.  */

    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Class held: ");
        int n1=sc.nextInt();

        System.out.println("Class attented: ");
        int n2=sc.nextInt();

        System.out.print("Medical cause (Y/N): ");
        char medical = sc.next().charAt(0);

        double attendance = (n2 * 100.0) / n1;

        if (attendance >= 75 || medical == 'Y' || medical == 'y') {
            System.out.println("Student is allowed to sit for the exam.");
        } else {
            System.out.println("Student is not allowed to sit for the exam.");
        }
    }
    
}
