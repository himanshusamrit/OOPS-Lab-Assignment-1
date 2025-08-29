import java.util.*;
public class Question_2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Salary for Company 1: ");
        long salary1=sc.nextLong();

        System.out.println("Enter Salary for Company 2: ");
        long salary2=sc.nextLong();

        System.out.println("Enter salary for Company 3: ");
        long salary3=sc.nextLong();

        if(salary1>salary2 && salary1>salary3){
            System.out.println("Company 1 offer the higher salary.");
        }
        else if(salary2>salary1 && salary2>salary3){
            System.out.println("Company 2 offer the highest salary.");
        }
        else{
            System.out.println("Company 3 offers the highest salary.");
        }
    }
    
}
