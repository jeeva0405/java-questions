
import java.util.Scanner;

public class spy {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num =scan.nextInt();
        int sum=0,prod=1;
        while(num>0){
            int digits=num%10;
            sum+=digits;
            prod*=digits;
            num/=10;
        }
        System.out.println(sum==prod ? "spy num": "no spy");
        scan.close();
    }
    
}
