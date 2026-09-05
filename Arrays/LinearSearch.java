public class LinearSearch {
    public static int search(int[] arr, int num, int index){
        if(index == arr.length){
            return 0;
        }
        if (arr[index] == num) {
            return index;
        }
        return search(arr, num, index+1);
    }
    public static void main(String[] args) {
        int[] arr = {10, 15, 55, 78, 2};
        int found = search(arr, 78, 0);
        System.out.println(found);
    }
}
