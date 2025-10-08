
import java.util.Scanner;

public class ladderifelse {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n= scan.nextInt();
        if(n>0){
            System.out.println("pos");
        }
        else if (n<0){
            System.out.println("neg");
        }
        else{
            System.err.println("zero");
        }
    }
    
}
