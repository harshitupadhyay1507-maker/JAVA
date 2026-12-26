import java.util.*;
public class sensor{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Motion Sensor :");
        int m=sc.nextInt();
        System.out.println("Door Sensor :");
        int d=sc.nextInt();
        System.out.println("Window Sensor :");
        int w=sc.nextInt();
        if(m==1){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
        if(d==1){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
        if(w==1){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }

        
         System.out.print("Alarm Sensor : ");
         if(d==1){
            System.out.println("ON");
         }
         else{
            System.out.println("OFF");
         }
        
    }
}