
import java.util.Scanner;

public class leepyera2 {
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        int year=scan.nextInt();
        if((year%100==0 && year%400==0) ||(year %100==0 && year %4==0)){
            System.out.println("leap year");
        }
        else{
            System.out.println("non leap year");
        }
    }
    
}
