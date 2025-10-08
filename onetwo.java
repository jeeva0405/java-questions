import java.util.Scanner;
class onetwo {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("eneter the rows");
        int row=scan.nextInt();
        for(int i=1;i<=row;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    
}
