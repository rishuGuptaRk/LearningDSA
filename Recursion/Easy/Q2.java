package Recursion.Easy;
import java.util.Scanner;
// Natural number SUm;
public class Q2 {
    public static int sumNatural(int i, int n, int sum){
        if(i==n){
            return sum+=i;
        }
        sum+= i;
        return sumNatural(i+1, n, sum);
       
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n = ");
        int n = sc.nextInt();
        int result = sumNatural(1, n, 0);
        System.out.println("Sum = " + result);
        sc.close();
    }
}