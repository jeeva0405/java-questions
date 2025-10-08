import java.util.*;
public class number {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the number whether it is check");
        int num= scan.nextInt();
        if(num==0){
            System.out.println(" null or 0");
        }
        else if(num>=1){
            System.out.println("positive ");
        }
        else if (num<=1)
        {
            System.out.println("negative");

        
        }
    }
    
}
