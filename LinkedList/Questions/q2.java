
import java.util.Scanner;
import java.util.LinkedList;

public class q2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> list = new LinkedList<Integer>();
        System.out.println("Enter the number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter the elements: ");
        for(int i=0; i<n; i++){
            list.add(sc.nextInt());
        }
        System.out.println(list);
        for(int i=0; i<list.size(); i++){
            int num = list.get(i);
            if(num > 25){
                list.remove(i);
                i--;
            }else{
                continue;
            }
        }
        System.out.println(list);
        sc.close();
    }
}
