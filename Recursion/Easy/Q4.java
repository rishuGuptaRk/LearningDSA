//Power of x;
package Recursion.Easy;
import java.util.Scanner;
public class Q4{
    public static int power(int x, int n){
        if(n == 0){
            return 1;
        }
        return x * power(x, n-1);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number = ");
        int x = sc.nextInt();
        System.out.println("ENter power = ");
        int n = sc.nextInt();
        int result = power(x, n);
        System.out.println("Result = " + result);
        sc.close();
    }
}