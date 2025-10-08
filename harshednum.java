import java.util.Scanner;

public class harshednum {
    
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
          int sum=0;
        int temp=num;
        while(temp>0){
            sum+=temp%10;
            temp/=10;
        }
        System.out.println(num%sum==0 ?"harshed" :"not harshed"  );
    }

    
}
