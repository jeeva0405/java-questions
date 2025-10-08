
import java.util.Scanner;

public class nestedif {
    
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        int n = scan.nextInt();
        if(n>0) {
            if(n%2==0){
                System.out.println("postive odd");
            }
            else{
                System.out.println("negative odd");
            }

        }
        else{
            System.out.println("negative");
        }

    }
}

