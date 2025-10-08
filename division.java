public class division {
    public static void main(String[] args) {
        int n=412;
        int divi=10;
        while( divi>0){
            int digit =(n/divi)%10;
            System.out.println(digit);
            divi=divi/100;
        }
    }
    
}
