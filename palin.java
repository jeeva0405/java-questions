
import java.util.Scanner;

public class palin {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String value=scan.nextLine();
        boolean output=isPalin(value);
        System.out.println(output);
    }
    static boolean isPalin(String s1){
        String s=s1.toLowerCase();
        int i=0,j=s.length()-1;
        while(i<j){
            if(!(Character.isLetterOrDigit(s.charAt(i))))
            i++;
            else if(!(Character.isLetterOrDigit(s.charAt(j))))
            j--;
            else{
                if(s.charAt(i)!= s.charAt(j))
                return false;
                i++;
                j--;

            }
        }
        return true;

    }
    
}
