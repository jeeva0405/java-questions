import java.util.Arrays;
import java.util.Scanner;

class arraysstring{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int size=scan.nextInt();
        int [] value =new int[size];
        for (int i=0;i<size;i++){
            value[i]=scan.nextInt();

        }
        System.out.println(Arrays.toString(value));
        
    }
}