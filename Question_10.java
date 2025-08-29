import java.util.*;
public class Question_10 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter total classes held: ");
        int total=sc.nextInt();

        System.out.println("Enter classes attendance: ");
        int attendance=sc.nextInt();

        if(attendance>=75){
            System.out.println("Student is allowed to sit for the exam.");
        }
        else{
            System.out.println("Not allowed");
        }
    }
    
}
