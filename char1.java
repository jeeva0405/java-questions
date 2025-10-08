import java.util.Scanner;

public class char1{
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        char ch=scan.next().charAt(0);
        if((ch>='A'&&ch<='Z')||(ch>='a'&&ch<='z')){
            System.out.println("alphabet");}
            else if(ch>='1'&& ch<='9'){
                System.out.println("number");
        }
        else{
            System.out.println("special");
        }
      
    }
}            