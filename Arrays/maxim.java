public class maxim {
    public static int maximum(int[] arr, int index){
        if (index == arr.length-1) {
            return arr[index];
        }
        int max = maximum(arr, index+1);
        if(arr[index]>max){
            return arr[index];
        }
        else{
            return max;
        }

    }
    public static void main(String[] args) {
        int[] arr = {10, 12 , 41, 3};
        System.out.println(maximum(arr, 0));

    }
}