import java.util.Scanner;

class lefttoright{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
       /// int count=0
        while(n>0){
            System.out.println(n%10+" ");
        //    count ++;
            n/=10;
        }
    }
}