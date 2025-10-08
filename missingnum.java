

class missingnum{
    public static void main(String[] args) {
       //t n=scan.nextInt();
       // int[] arr=new int[n];
        int[] arr ={3,1,0};
       


        System.out.println(themissingNum(arr));

    }
    private static int themissingNum(int []arr){
        int length=arr.length;
        int total = length*(length+1)/2;
        for(int num :arr){
            total -=num;
        }
        return total;


    }
}