import java.util.Scanner;

class hello{
    public static void main(String args[]) 
    {
        Scanner scan =new Scanner(System.in);
        System.out.println("enter your name");
        String name = scan.nextLine();
        System.out.println("enter your age");
        int age = scan.nextInt();
        scan.nextLine();
        System.out.println("enter your address");
        String adress = scan.nextLine();
        System.out.println("my name is " + name);
        System.out.println("my age is " + age);
        System.out.println("i am living in " + adress);
    }
}