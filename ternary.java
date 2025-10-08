import java.util.Scanner;
public class ternary {
    public static void main (String args[]){
        Scanner scan=new Scanner(System.in);

        System.out.println("enter your whether");
        String whether = scan.nextLine();

        String wheather= (whether.equals("sunny")?"go outside":"stay indoors");

        System.out.println(wheather);
    }
    
}
