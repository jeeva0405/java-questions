
import java.util.Scanner;
class elseif {
    public static void main (String args[]){

        Scanner scan = new Scanner(System.in);
        System.out.println("enter your salary");

        int salary=scan.nextInt();
        System.out.println("enter your age");
        int age = scan.nextInt();

        if (salary>20000 || age >25){
            System.out.println("yore eligible for loan");
        }
        else {
            System.out.println("you are not elligible for laon");
        }
        System.out.println("enter your loan amount");
        int loan =scan.nextInt();

        if(loan<50000){
            System.out.println("you are eligible for laon");

        }
        else 
         {
            System.out.println("you are not eligible for loan");
        }





       

}