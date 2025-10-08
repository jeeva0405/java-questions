import java.util.Scanner;
public class star {
    public static void main(String[] args) {
        Scanner scan=new Scanner (System.in);
        System.out.println("enter the row");
        int r=scan.nextInt();

        System.out.println("enter the column");
        int c =scan.nextInt();
        for(int i=1;i<=r;i++){
            for(int j=1;j<=i;j++){
                if(i==1 || j==1 || i==r || j==c){
                    System.out.print(" * ");
                }
                else{
                    System.out.print(" ");
                }


            }
             System.out.println();
        }
       
    }
    
}
