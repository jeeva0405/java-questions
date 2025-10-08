
import java.util.Scanner;

class fibonacciseries{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("fibonacciseries enter the terms");
        int n =scan.nextInt();

        int first=0, second=1;
        System.out.print("fibonacci are :");

        for(int i=1;i<=n;i++){
            System.out.print(first +" ");
            int next=first+second;
            first=second;
            second=next;
            
        }
    }
}