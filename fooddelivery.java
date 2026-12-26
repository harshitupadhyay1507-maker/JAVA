import java.util.*;
public class fooddelivery{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Price of Item 1:");
        float i1=sc.nextInt();
        System.out.println("Quantity 1 :");
        float q1=sc.nextInt();
        System.out.println("Price of Item 2:");
        float i2=sc.nextInt();
        System.out.println("Quantity 2 :");
        float q2=sc.nextInt();
        System.out.println("Price of Item 3:");
        float i3=sc.nextInt();
        System.out.println("Quantity 3 :");
        float q3=sc.nextInt();
        float c1=i1*q1;
        float c2=i2*q2;
        float c3=i3*q3;
        float T=c1+c2+c3;

        System.out.println("Total coat (before Tax ) : "+T);
        float st=T*(5f/100f);
        float t=T+st;
        System.out.println("Sales Tax : "+st);
        System.out.println("Total Cost (include Tax) : "+t);





    } 
}