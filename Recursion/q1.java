package Recursion;

public class q1 {
    public static int printNum(int n){
        if(n==0){
            return 1;
        }
        System.err.println(n);
        return printNum(n-1);
    }
    public static void main(String[] args){
        printNum(6);
    }
}
