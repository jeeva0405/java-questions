
import java.util.Scanner;

public class rotationinput {
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        System.out.println("enter the string");
        String s1=scan.nextLine();
        System.out.println("check the string");
        String s2=scan.nextLine();
        System.out.println(rotation(s1,s2));
    }
    private static boolean rotation(String s1,String s2){
        return s1.length()==s2.length() && (s1+s2).contains(s2);
    }
    
}

