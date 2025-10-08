import java.util.Scanner;

public class charlet {
    
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        char ch=scan.next().charAt(0);
        System.out.println(Character.isLetter(ch));
          System.out.println(Character.isDigit(ch));
            System.out.println(!(Character.isLetterOrDigit(ch)));
    }
}
