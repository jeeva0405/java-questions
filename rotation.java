
import java.util.Scanner;

public class rotation {
    public static void main(String args[]) {
        Scanner scan =new Scanner(System.in);
        System.out.println("enter the string");
        String n1=scan.nextLine();
        System.out.println("whether check the string to enter");
        String n2=scan.nextLine();
        // Your code here
       // String n1= "abcd";
      //  String n2 = "bcda";
        System.out.println(isRotation(n1,n2));
    }
    private static boolean isRotation(String n1,String n2){
        return (n1+n2).contains(n2);
    }
}
