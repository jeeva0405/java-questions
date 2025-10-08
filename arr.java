class reversearr{
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int n = arr.length;
        int[] reversedArr = new int[n];
        
        for (int i = 0; i < n; i++) {
            reversedArr[i] = arr[n - 1 - i];
        }
        
        System.out.print("Reversed array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(reversedArr[i] + " ");
        }
}
    
}
