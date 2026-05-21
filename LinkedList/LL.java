// If need to search we'll use ArrayList
// If need to insert or delete we'll use LinkedList
// import java.util.LinkedList;
// This is without collection
class LL{
    private int size;
    Node head;
    class Node{
        String data;
        Node next;

        Node (String data){
            this.data = data;
            this.next = null;
            size++;
        }
    }
        public void addFirst(String data){ //first element
            Node newNode = new Node(data);
            if(head == null){
                head = newNode;
                return;
            }
             
            newNode.next = head;
            head = newNode;
        } 
        public void addLast(String data){ //last element
            Node newNode = new Node(data);
            if(head == null){
                head = newNode;
                return;
            }
            Node currNode = head; // traverse
            while(currNode.next != null){
                currNode = currNode.next;
            }
            currNode.next = newNode; //i.e null
        }

        public void print(){ //print
            Node currNode = head;
            while(currNode != null){
                System.out.print(currNode.data + " -> ");
                currNode = currNode.next;
            }
            System.out.println("NULL");


            //delete
            
            
        }
        public void deleteFirst(){
                if(head == null){
                    System.out.println("THe list is empty");
                    return;
                }
                size--;
                head = head.next;
            }
        public void deleteLast(){
            if(head == null){
                System.out.println("The list is empty");
                return;
            }
            size--;
            if(head.next == null){ //-----(1)
                head = null;
                return;
            }
            Node secondLast = head;
            Node lastNode = head.next; //head.next = null -> lastNode.next = null (so we'll use ----(1))
            while(lastNode.next != null){//null.next? error so we'll use (1)
                lastNode = lastNode.next;
                secondLast = secondLast.next;
            }
            secondLast.next = null; 
            }
        public int getSize(){
            return size;
        }
    public static void main(String args[]){
        LL list = new LL();
        list.addFirst("a");
        list.addFirst("is");
        list.addFirst("this"); //list.add() - this consider addLast
        list.addLast("list");
        list.print();


        list.deleteFirst();
        list.print();

        list.deleteLast();
        list.print();
        

        System.out.println(list.getSize());
    }
}