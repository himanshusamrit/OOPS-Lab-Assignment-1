import java.util.*;
public class Question_12 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter age of friend 1: ");
        int a1=sc.nextInt();

        System.out.println("Enter age of friend 2: ");
        int a2=sc.nextInt();

        System.out.println("Enter age of friend 3: ");
        int a3=sc.nextInt();

        if(a1>a2 && a1>a3){
            System.out.println("Oldest: Friend 1");
        }
        else if(a2>a1 && a2>a3){
            System.out.println("Oldest: Friend 2");
        }
        else if(a3>a2 && a3>a1){
            System.out.println("Oldest: Friend 3");
        }
        else{
            System.out.println("All are oldest");
        }

        if(a1<a2 && a1<a3){
            System.out.println("Youngest: Friend 1");
        }
        if(a2<a1 && a2<a3){
            System.out.println("Youngest: Friend 2");
        }
        if(a3<a1 && a3<a2){
            System.out.println("Youngest: Friend 3");
        }
        else{
            System.out.println("Both are Youngest.");
        }

    }
    
}
