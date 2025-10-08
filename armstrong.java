import java.util.*;
public class armstrong {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
        int temp=num;
        int sum=0;
        int digits=String.valueOf(num).length();
        while(temp>0){
            int d=temp%10;
            sum+=Math.pow(d, digits);
            temp/=10;


                
        }
        System.out.println(sum==num ?"yes" :"no");
    }    
    
    
}
