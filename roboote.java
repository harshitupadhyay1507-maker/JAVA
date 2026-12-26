import java.util.*;
public class roboote{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Press any button from 1 to 3");
        int button=sc.nextInt();
        switch(button){
            case 1:
                System.out.println("Helllo... MR Welcome to JAVA WORLD ");
                break;
        case 2: 
        System.out.println("HII...MR \nWhats your name?");
        String name =sc.next();
        System.out.println("Hello "+name+ "Welcome to JAVA WORLd");
        break;
        case 3:
            System.out.println("BYE...");
            break;
            default:
                System.out.println("---Nikal ja jahan se---");
        }
    }

    
}