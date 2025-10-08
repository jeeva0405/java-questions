
import java.util.Scanner;

class anagram{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the string");
        String s1=scan.nextLine();
        System.out.println("enter the check string");
        String s2=scan.nextLine();
        System.out.println(anagram(s1, s2));
    }
    private static boolean anagram(String s1, String s2){
        if(s1.length()!=s2.length()){
            return false;
        }
        int[] count=new int[26];
        for(int ch: s1.toCharArray()){
            count[ch-'a']++;
        }
        for(int ch:s2.toCharArray()){
            count[ch-'a']--;
        }
        for(int i=1;i<26;i++){
            if(count[i]!=0){
                return false;
            }
        }
        return true;

    
    }
}