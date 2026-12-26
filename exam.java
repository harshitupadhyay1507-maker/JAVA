import java.util.*;
public class exam{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Maths :");
        int m=sc.nextInt();
        System.out.println("science :");
        int s=sc.nextInt();
        System.out.println("English :");
        int e=sc.nextInt();
        int total=m+s+e;
        System.out.println("Total Score :"+total);
        if(m>=40&s>=40&e>=40){
            System.out.println("PASS");
        }
        else{
            System.out.println("Fail");
        }

    }
}