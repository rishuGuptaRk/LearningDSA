public class syntax{
    public static int printNum(int n){
        if(n==6){ // base case
            return 1; // code run successfully
        }
        System.out.println(n); // print n (1 to n)
        return printNum(n + 1); // from 1 to 6(base case)
    }
    public static void main(String[] args){
        printNum(1);
    }   
}
