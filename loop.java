import java.util.Scanner;

class loop
{

    public static void main (String args[]){
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the number");
        int a=scan.nextInt();
        System.out.println("enter the number");
        int b= scan.nextInt();
        int evencount=0;
        int oddcount=0;

        for(int i=a; i<=b;i++){
            if(i%2==0){
                evencount=evencount+1;
            }
            else{
                oddcount=oddcount+1;
            }
        }

        System.out.println("even count is "+evencount);
        System.out.println("odd count is "+oddcount);
    }
}
