import java.util.*;
public class mallcalculater{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
         System.out.println("Enter the price of biscit :");
         int br=sc.nextInt();
        System.out.println("Enter the Amount of biscit :");
        int b=sc.nextInt();
         System.out.println("Enter the price of Namkeen :");
         int nr=sc.nextInt();
        System.out.println("Enter the Amount of Namkeen :");
        int n=sc.nextInt();
        int bp=b*br;
        int np=n*nr;
        System.out.println("Total Amount of Biscuit :" + bp);
        System.out.println("Total Amount of Namkeen :" + np);
        System.out.println("Total Amount of your card is :" + (bp + np));
    }
}