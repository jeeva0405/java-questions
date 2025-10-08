
import java.util.Scanner;

class posnegzero{
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        float a=scan.nextInt();
        if(a>=1){
            System.out.println(a + "is positive");
        }else if(a<1){
            System.out.println(a + "is negative");
        }else  if(a==0){
            System.out.println(a + "is zero");
        }
    }
}        