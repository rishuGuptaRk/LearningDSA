public class bubbleSort {
    public static void sort(int arr[]){
        int n = arr.length;
        for(int i=0; i<n-1; i++){
            boolean swapped = false;
            for(int j=0; j<n-1; j++){
                
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swapped = true;

                }
            }
                if(!swapped){
                    break;
            }
        }
    }
    public static void main(String[] args){
        int arr[] = {7, 8, 3, 1, 2};
        sort(arr);
        for(int num : arr){
            System.out.print(num + " ");
        }
    }
}
