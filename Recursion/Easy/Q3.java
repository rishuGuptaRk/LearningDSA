package Recursion.Easy;
import java.util.Scanner;
//Factorial of n
public class Q3 {
    public static int factorial(int i, int n, int mul){
        if(n < 0){
                System.out.println("Negtive number detected");
                return 0;
            }
        if(n == 0){
                return mul = 1;
            }
        if(i == n){
            mul = mul * i;
            return mul;
        }
        mul *= i;
        return factorial(i+1, n, mul);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int result = factorial(1, n, 1);
        System.err.println("Factorial = " + result);
    }
}
