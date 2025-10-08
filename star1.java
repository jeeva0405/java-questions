import java.util.Scanner;
class star1 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the rows");
        int a =scan.nextInt();
        for(int i=1;i<=a;i++){
            for(int j=1;j<=4;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        
    }
    
}
