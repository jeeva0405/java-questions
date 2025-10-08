
import java.util.Scanner;

class posneg{
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
        if(num>=1){
            System.out.println("pos");
        }else if (num<1) {
            System.out.println("neg");
            
        }else if(num==0){
            System.out.println("zero");
        }
    }
}        