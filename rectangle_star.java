import java.util.*;
public class rectangle_star{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter how many row print : ");
        int r=sc.nextInt();
        System.out.println("Enter how many Coloumb print :");
        int c=sc.nextInt();
        for(int i=1; i<=r; i++){
            for(int j=1; j<=c; j++){
                System.out.print("* ");
            }
            System.out.println("");
        }


    }
}