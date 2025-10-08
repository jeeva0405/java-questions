
import java.util.Scanner;

public class equal {
    public static void main (String args[]){
        Scanner scan=new Scanner (System.in);
        System.out.println("enter a number");
        int num1=scan.nextInt();
        System.out.println("enter a number ");
        int num2=scan.nextInt();


       // int num1= 20;
        //int num2=30;

        if(num1>num2){

            System.out.println("num1 is greater than num2");
        }
        else{
            System.out.println("num1 is not greater than num2");
        }
    }
    
}
