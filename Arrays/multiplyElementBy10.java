public class multiplyElementBy10 {
    // public static void main(String[] args) {
    //     int[] arr = {10, 11, 12};
    //     int n = arr.length;
    //     for(int i=0; i<n; i++){
    //         arr[i] = arr[i] * 10;
    //     }
    //     for(int i=0; i<n; i++){
    //         System.out.print(arr[i] + " ");
    //     }
    // }
    public static void multiplyBy10(int[] arr, int index){
        //base case
        if (index == arr.length) {
            return;
        }
        //recusrive case
        arr[index] = arr[index] * 10;
        multiplyBy10(arr, index + 1);
    }
    public static void main(String[] args) {
        int[] arr = {10, 12 , 15};
        multiplyBy10(arr, 0);
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        
    }
}
