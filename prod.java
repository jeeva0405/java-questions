import java.util.Scanner;

public class prod {
     public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
        int prod=1;
        if(num==0){
            System.out.println(num);
        }else{
        while(num>0){
            prod*=num%10;     
                num/=10;
               
        }
         System.out.println(prod);
        
     }
    }    
    
}
