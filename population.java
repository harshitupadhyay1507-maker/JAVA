import java.util.*;
public class population{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the population of the city :");
        int pop =sc.nextInt();

       float  population1 = pop+(pop*(20/100.00f));
       float  population2 = pop+(pop*(30/100.00f));
        System.out.println("The population of 1 year :"+population1);
        System.out.println("The population  of 2 year :"+population2);
    }
}