import java.util.Scanner;

class lower{

    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        String value=scan.nextLine();
        System.out.print(lowercase(value));
        
    }
    static String lowercase(String s){
        char ch[]=s.toCharArray();
        for (int i=0;i<s.length();i++){
            if(ch[i]>='A'&& ch[i]<='Z')
            ch[i]=(char)(ch[i]+32);
        }
        return new String(ch);
    }
}