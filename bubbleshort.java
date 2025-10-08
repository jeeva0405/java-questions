 import java.util.Scanner;
 class bubbleshort {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the values:");
        int n=scan.nextInt();
        int[] arr=new int[n];
          System.out.println("Enter the values:");
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }
        int temp=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(arr[j+1]<arr[j]){
                    temp=arr[j+1];
                    arr[j+1]=arr[j];
                    arr[j]=temp;
                }
          
                

                }

            }
            for(int k=0;k<n;k++){
                System.out.print(arr[k]+"");
            }
        }
        
    }
    
