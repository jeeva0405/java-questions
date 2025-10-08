import java.util.Scanner;

public class centerdigit {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String num=scan.nextLine();
        int len=num.length();
        if(len%2==2){
            System.out.println(num.charAt(len/2));
        }
        else{
            System.out.println(-1);
        }

    

    }    
    
}
