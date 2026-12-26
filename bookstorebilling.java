import java.util.*;
public class bookstorebilling {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Price of Book 1:");
        float a =sc.nextFloat();
        System.out.println("Price of Book 2:");
        float b =sc.nextFloat();
        System.out.println("Price of Book 3:");
        float c =sc.nextFloat();
        float total=a+b+c;
        float discount=0;
        System.out.println("Total Amouont :"+total);
        if(total>=500){
        discount = total * (10f/100f);
        }
        System.out.println("Discount :"+discount);
        float finalA = total - discount;
        System.out.println("Final Amount :" + finalA);
        

        
    }
}