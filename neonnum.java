
import java.util.Scanner;

class neonnum{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num =scan.nextInt();
        int sq=num*num;
        int sum=0;
        while(sq>0){
            sum+=sq%10;
            sq/=10;

        }
        if(sum==num){
            System.out.println("neone number");
        }
        else{
            System.out.println("not neone number");
        }
    }
}