
import java.util.Scanner;

public class age {
    public static void main(String[] args) {
        Scanner  scan =new Scanner(System.in);
        System.out.println("enter  the age ");
        int age = scan.nextInt();
        if(age>=1&& age<=10){
            System.out.println("child");
        }
         if(age>=11&& age<=18){
            System.out.println("teenage");
        }
         if(age>=19&& age<=25){
            System.out.println("youngster");
        } 
        if(age>=26&& age<=50){
            System.out.println("adult");
        } 
        if(age >51){
            System.out.println("grand father  or  grand mother" );
        } 
    
    }
    
}
