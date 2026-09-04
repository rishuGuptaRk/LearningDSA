package Recursion;

public class reverseArray {
    public static int reverse(int[] arr){
        int i = arr.length;
        if(arr.length>0){
            return 1;
            i--;
        }
        return reverse(arr[i-1]);
    }
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        reverse(arr);
    }
}
