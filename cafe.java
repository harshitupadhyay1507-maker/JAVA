import java.util.*;
public class cafe{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Coffee Price :");
        float c=sc.nextFloat();
        System.out.println("Cake Price :");
        float ca=sc.nextFloat();
        System.out.println("Sandwich Price :");
        float s=sc.nextFloat();

        System.out.println("Coffee Price : "+c+"(float),"+(int)c+"(int)");
        System.out.println("Cake price :"+ca+"(float),"+(int)ca+"(int)");
        System.out.println("Sandwich Price :"+s+"(float),"+(int)s+"(int)");
    }
}