import java.util.Scanner;

public class collatz {
    
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
        while(num!=1){
            System.out.print(num+" , ");
            num=(num%2==0)?num/ 2 :3* num+1;
       }
       System.out.print("1");
    }    
    
}
