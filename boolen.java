
import java.util.Scanner;

class boolen{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("is it raining?");
        String rain= scan.nextLine();
        
        boolean rain = true;

        if(rain)
        {
            System.out.println("take an umberlla");

        }
        else
        {
            System.out.println("no need take an unberlla");

        }
    }

}