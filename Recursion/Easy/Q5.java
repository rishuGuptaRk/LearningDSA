package Recursion.Easy;
import java.util.Scanner;
// fibonacci number
public class Q5 {
    public static int f(int n){
        if(n==0 || n==1){
            return n;
        }
        return f(n-1) + f(n-2); // Multiple Recursion
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0; i<=n; i++){
            System.out.print(f(i) + " ");
        }
    }
}
