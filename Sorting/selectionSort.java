import java.util.Scanner;
public class selectionSort{
    public void sort(int arr[]){
        int n = arr.length;
        int minIndex;
        int temp;
        for(int i = 0; i<=n-2; i++){
            minIndex = i;
            for(int j= i+1; j<=n-1; j++){
                if(arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;

            
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        int n;
        System.out.println("Enter Length of the array: ");
        n = sc.nextInt();
        int arr[] = new int[n];
        
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        

        selectionSort obj = new selectionSort();
        obj.sort(arr);

    System.out.println("Sorted array: ");
    for (int i = 0; i < arr.length; i++)
        System.out.print(" " + arr[i]);
    }
}