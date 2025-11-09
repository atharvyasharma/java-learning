class bubble_Sort {
    static void bubbleSort(int[] arr){
         int n= arr.length;
         int temp=0;
        for(int i=0; i<n-1; i++){
            
            for(int j=0; j<n-i-1; j++){
                
                if(arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        for(int i=0; i<n; i++) System.out.print(" "+arr[i]);
        
    }
    public static void main(String[] args) {
        int[] nums ={7,12,9,11,3};
        
         bubbleSort(nums);
        
    }
}
