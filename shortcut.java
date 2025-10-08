import java.util.Scanner;

public class shortcut {
    public static void main(String[] args) {
      //  Scanner scan =new Scanner(System.in);
     //   int n=scan.nextInt();
      //  System.out.println(angle(n));
      int n=5;
      angle(n);

    }
    private static void angle(int n){
        for(int i = 0; i < n; i++){

        
        System.out.println(" ".repeat(i) + "* ".repeat(n - i));
        }
    } 
    

    
}
