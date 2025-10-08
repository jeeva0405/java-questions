import java.util.Scanner;
class school {
    String passorfail(int marks){

        if(marks/4 <=35){
            System.out.println("pass");
            return "pass";
        }
        else{
            System.out.println("fail");
            return "fail";
        }

    }
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        
        System.out.println("enter the marks");
         int a=scan.nextInt();
          int b=scan.nextInt();
           int c=scan.nextInt();
            int d=scan.nextInt();
        int marks=scan.nextInt(a+b+c+d);
        school obj1=new school();
       String result= obj1.passorfail(marks);
    }
    
}
