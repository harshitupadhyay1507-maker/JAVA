import java.util.*;
public class movie_revenue{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Number of Standard Tickets :");
        int s=sc.nextInt();
        System.out.print("Price per Ticiker : ");
        int p1=sc.nextInt();
        System.out.print("Number of Premimum Tickets :");
        int p=sc.nextInt();
        System.out.print("Price per Ticiket : ");
        int p2=sc.nextInt();
        System.out.print("Number of VIP Ticket : ");
        int v=sc.nextInt();
        System.out.print("Price of Ticiket : ");
        int p3=sc.nextInt();
        int rs=s*p1;
        int rp=p*p2;
        int rv=v*p3;
        int t=rs+rp+rv;
        System.out.println("Revenue from standerd ticket :"+rs);
        System.out.println("Revenue from Premimum ticket :"+rp);
        System.out.println("Revenue from VIP ticket :"+rv);
        System.out.println("Total Revenue : "+t);


    }
}