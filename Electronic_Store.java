import java.util.*;
public class Electronic_Store{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);
        System.out.print("Number of Smartphone Sold :");
        float s=sc.nextFloat();
        System.out.print("Price per Smartphone :");
        float ps=sc.nextFloat();
        System.out.print("Number of Laptop :");
        float l=sc.nextFloat();
        System.out.print("Price per Laptop :");
        float pl=sc.nextFloat();
        System.out.print("Number of Tablets :");
        float t=sc.nextFloat();
        System.out.print("Price per Tablate :");
        float pt=sc.nextFloat();
        float rs=s*ps;
        float rl=l*pl;
        float rt=t*pt;
        float T=rt+rl+rt;
        System.out.println("Revenue from Smartphone :"+rs);
        System.out.println("Revenue from Laptop :"+rl);
        System.out.println("Revenue from Tablate :"+rt);
        System.out.println("Total Revenue : "+T);

    }
}