// Average of an Array
public class average {
    public static double averageNum(double[] num, int index){
       // base case
        if(index == num.length){ // base case
            return 0;
        }
        //recursive case
        return num[index] + averageNum(num, index+1); // add number and increase count by one
    }
    public static void main(String[] args) {
        double[] num = {10, 15 , 72}; // 0 1 2 
        double sum  = averageNum(num, 0); 
        double average = sum / num.length;
        System.out.println("Average: " + average);
    }
}