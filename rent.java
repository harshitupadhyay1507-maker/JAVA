import java.util.*;
public class rent{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the day :");
        int d=sc.nextInt();
        System.out.println("Rate of Gadget 1 :");
        float g1=sc.nextFloat();
        System.out.println("Rate of Gadget 2 :");
        float g2=sc.nextFloat();
        System.out.println("Rate of Gadget 3 :");
        float g3=sc.nextFloat();
        float c1=g1*d;
        float c2=g2*d;
        float c3=g3*d;
        System.out.println("Cost for Gadget 1 :"+c1);
        System.out.println("Cost for Gadget 2 :"+c2);
        System.out.println("Cost for Gadget 3 :"+c3);
        float T=c1+c2+c3;
        System.out.println("Total rentel coast :"+T);
    }

}