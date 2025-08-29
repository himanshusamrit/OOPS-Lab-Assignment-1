import java.util.*;
public class Question_1{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter score for Test 1: ");
        int Test1=sc.nextInt();

        System.out.println("Enter score for Test 2: ");
        int Test2=sc.nextInt();

        if(Test1>Test2){
            System.out.println("Test 1 has higher score.");
        }
        else if(Test2>Test1){
            System.out.println("Test 2 has higher score.");
        }
        else{
            System.out.println("Both are Equal.");
        }
    }
}