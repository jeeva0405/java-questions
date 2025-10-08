
import java.util.Scanner;

class string {
    public static void main (String args[]){
        Scanner scan=new Scanner (System.in);
        System.out.println("enter the number");
        int num = scan.nextInt();
      

        


        if(num%3==0)
        {
            System.out.println("yeah its divisible by 3");

        }
        else{
            
            System.out.println(" it's not divisible by 3");

        }
        if(num%5==0)
        {
            System.out.println("yeah it's divisible by 5");

        }
        else{
            System.out.println("it's not divisible by 5");
        }



       

    }
}