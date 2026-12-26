import java.util.Scanner;
public class user_se_input{

    public static void main(String[] args){
        //Input from user
        Scanner sc=new Scanner(System.in);
        String name = sc.next();
        System.out.println(name);
        System.out.println("Enter the value of a");
        int a =sc.nextInt();
        System.out.println("Enter the value of b");
        int b =sc.nextInt();

        int sum=a+b;
        System.out.println("Sum of a and b : "+sum);
        float div=a/b;
        System.out.println("Divesion :"+div);
        

        
    }
}
