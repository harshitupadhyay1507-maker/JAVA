import java.util.*;
public class conditions {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the age :");
        int age=sc.nextInt();
        System.out.println("Enter the Exp");
        int exp=sc.nextInt();
        if(age>18){
            System.out.println("Eligable");

        }
        else{
            System.out.println("Not Eligable");
        }
        if(exp==0){
            System.out.println("ZERO");
        }
        else if(exp<0){
            System.out.println("NEGATIVE");
        }
        else if(exp>0){
            System.out.println("POSITIVE");
        }
    }
    
}