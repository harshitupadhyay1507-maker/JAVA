import java.util.*;

public class Calculatar{
 
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);

    System.out.println("Enter the a number :");
    int a=sc.nextInt();
    System.out.println("Enter the b number :");
    int b=sc.nextInt();
    System.out.println("Enter the operation :");;
    char n=sc.next().charAt(0);
    switch(n){
        case '+':
        System.out.println(a+b);
        break;
        case '-': 
        System.out.println(a-b);
        break;
        case '*':
        System.out.println(a*b);
        break;
        case '/':
        System.out.println(a/b);
        break;
        case '%':
        System.out.println(a%b);
        break;
        default:
            System.out.println("invalid opration");
    }
}
}