import java.util.Scanner;

public class digits {
      public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        String num=String.valueOf(n);
        for(int i=0;i<num.length();i++){
            System.out.print(num.charAt(i)+ " ");
        }
      }    
    
}
