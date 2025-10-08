import java.util.Scanner;

public class atm {
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        int n=scan.nextInt();
        switch(n){
            case 1:
            System.out.println("balace check");break;
            case 2:
            System.out.println("deposit");break;
            case 3:
            System.out.println("withdraw");break;
            case 4:
            System.out.println("thank you! ");break;
            default:
            System.out.println("enter the 1-3 for banking or enter 4 to exit");
        }


    
    }
    
}
