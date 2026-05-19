import java.util.LinkedList;

public class syntax {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<String>();
        list.addFirst("a"); //addFirst() is used to add an element at the beginning of the list
        list.addLast("is");
        list.addLast("List");
        System.out.println(list);
        list.removeFirst();
        // list.removeLast(); // removeLast() is used to remove the last element of the list
        System.out.println(list);

        System.out.println(list.size());

        for(int i=0; i<list.size(); i++){
            System.out.print(list.get(i) + " -> "); //get(i) is used to get the element at index i
        }
        System.out.println("NULL");

        list.remove(1); // remove(index) is used to remove the element at index
        System.out.println(list);
    }
}
