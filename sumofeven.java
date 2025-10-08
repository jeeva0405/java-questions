import java.util.Scanner;

public class sumofeven {
     public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
        int sum=0;
        while(num>0){
            int d=num%10;
            if(d%2==0)
                sum+=d;
                num/=10;
        }
        System.out.println(sum);
     }    
    
}
