
public class LL {
    Node head;
    private int size;
    class Node{
        String data;
        Node next;

        Node(String data){
            this.data = data;
            this.next = null;
            size++;
        }
        
    }

    // add - first
    public void addFirst(String data){
            Node newNode = new Node(data);
            if(head == null){
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }

    // add - last
    public void addLast(String data){
        Node newNode = new Node(data);
        if(head == null){
                head = newNode;
                return;
            }
            Node currNode = head; // we cant traverse head we will loose many infos about head
        while(currNode.next != null){ //traverse
            currNode = currNode.next;
        }
        currNode.next = newNode;
    }
    // print 
    public void print(){
        if(head == null){
                System.out.println("List is empty");
                return;
            }
        Node currNode = head; // we cant traverse head we will loose many infos about head
        while(currNode != null){ //traverse
            System.out.print(currNode.data + " " + "->");
            currNode = currNode.next;
        }
        System.out.println("NULL");
    }
    public void deleteFirst(){
        if(head == null){
            System.out.println("the list is empty");
            return;
        }
        size--;
        head = head.next; // if head shift the "first" head will be gone forever.
    }
    public void deleteLast(){ // make second last next = null
        if(head == null){ // Corner cases - Speacial cases
            System.out.println("the list is empty");
            return;
        }
        size--;
        if(head.next == null){ // ---(1)
            head = null;
            return;
        }
        Node secondLast = head;
        Node lastNode = head.next; // head.next = null -> lastNode = null
        while(lastNode.next != null){ // null.next is not possible so we'll get an error; so we'll use -(1)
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
        list.addFirst("THis");
        list.addLast("list");
        list.print();
        System.out.println(list.getSize());
        // System.out.println(list.size); --> Dont use this | Expose the internal variable
        list.deleteFirst();
        list.print();
         System.out.println(list.getSize()); // This is perfect | Encapsulation

    }
}
