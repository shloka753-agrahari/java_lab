

class Node {
    int val;
    Node next;
    Node prev;
}
//create a doubley linked list
public class que1 {
    public static void main(String[] args) {
        int n = 5;
        Node head = null, prev = null;
        for (int i = 1; i <= n; i++) {
            //create a new node
            Node newNode = new Node();
            newNode.val = i * 10;
            newNode.next = null;
            newNode.prev = null;
            System.out.print(newNode.val + "->");
            //create if head is already exists if not make the head as curr none
            if(head==null) head = newNode;
            //now join the curr node
            newNode.prev = prev;
            if(prev!=null) prev.next = newNode;
            prev = newNode;
         


        



        }
    }
}