// ITERATE METHOD
// No extra memory used
// Time complexity: O(n)
// Space complexity: O(1)
// We'll use three pointers; curr, prev, next
// THis is a iterate method...
public class Reverse {
        Node head;
        class Node {
            int data;
            Node next;
            Node (int data){
                this.data = data;
                this.next = null;
            }
        }
        public void addFirst(int data){
                Node newNode = new Node(data);
                if(head == null){
                    head = newNode;
                    return;
                }
                newNode.next = head;
                head = newNode;
            }
            public void addLast(int data){
                Node newNode = new Node(data);
                if(head == null){
                    head = newNode;
                    return;
                }
                Node currNode = head;
                while(currNode.next != null){
                    currNode = currNode.next;
                }
                currNode.next = newNode; //i.e null
            }
            public void print(){
                Node currNode = head;
                while (currNode != null) {
                    System.out.print(currNode.data + " -> ");
                    currNode = currNode.next;
                }
                System.out.println("NULL");
            }

            public void reverseIterate(){
                if(head == null){
                    return;
                }
                if(head.next == null){
                    return;
                }
                Node prevNode = head;
                Node currNode = head.next;

                while(currNode != null){
                    Node nextNode = currNode.next;
                    currNode.next = prevNode;
                    
                    //update
                    prevNode = currNode;
                    currNode = nextNode;
                }
                head.next = null;
                head = prevNode;
            }
            // RECURSIVE METHOD
            // Time complexity - O(n)
            // Space complexity - O(1)  
            public Node reverseRecursive(Node head){
                if(head == null){
                    return head;
                }
                if(head.next == null){
                    return head;
                }
                
                Node newHead = reverseRecursive(head.next);

                head.next.next = head;
                head.next = null;
                return newHead;
            }

    public static void main(String[] args){
        Reverse list = new Reverse();
        list.addFirst(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.print();

        // list.reverseIterate();
        // list.print(); // ITERATE

        list.head = list.reverseRecursive(list.head);
        list.print();

    }
}
