public class InsertionSort{
    public void InsertionSort(int[] arr){
        int key;
        int n = arr.length;
        for(int i=1; i<=n-1; i++){ // 1 to n-1
            key = arr[i];
            int j = i-1;
            while(j>=0 && arr[j]>key){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key; // key should be shifted after all elements is sorted
        }
    }
    public static void main(String[] args){
        int arr[] = {7, 8 , 3, 1 , 2};
        InsertionSort obj = new InsertionSort();
        obj.InsertionSort(arr); 
        for(int num : arr){
            System.err.print(" " + num);
        }

    }
}