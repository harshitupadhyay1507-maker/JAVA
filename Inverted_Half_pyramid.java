import java.util.*;
public class Inverted_Half_pyramid{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of row :");
        int r=sc.nextInt();
       
        for(int i=1; i<= r; i++){
            for(int s=1; s<= i-1; s++){
        System.out.print("    ");
        }
    }
        
        for(int j=1; j<= r-i+1; j++){
            System.out.println("*   ");
        }
        System.out.println();
    }

}
}