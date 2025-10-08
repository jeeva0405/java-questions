import java.util.Scanner;

public class customer {
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
        int age =scan.nextInt();
        if (num==1){
            if(age<25){
                System.out.println("group1");
            }
            else if(age>=25 || age<45){
                System.out.println("group 3");
            }
        }
        else if(num==2){
            if(age<25){
                System.out.println("group 2");
            }
            else if(age>=25 || age<45){
                System.out.println("group 4");
            }
    }else{
        System.out.println(" All people over 45 years old");
    } 
}
}       
    

