class patern{
    public static void main(String[] args) {
        for(int i=1;i<3;i++){
            for(int j=3;j>i;j--)
                System.out.println(" ");
            
            for(int k=1;k<=j;k++){
                System.out.println("*");
            }
            System.out.println( );

        }
    }
}