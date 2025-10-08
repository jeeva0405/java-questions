import java.util.Scanner;

public class loup{
    
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        char ch=scan.next().charAt(0);
        System.out.println(Character.isLowerCase(ch));
          System.out.println(Character.isUpperCase(ch));
            System.out.println((Character.toUpperCase(ch)));
            System.out.println((Character.toLowerCase(ch)));
    }
}
