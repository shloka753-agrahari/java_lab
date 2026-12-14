class Node {
    int val;
    Node next;
    Node prev;
}
public class que4 {
    static boolean ispal(Node head){
        Node left = head, right = head;
        while( right.next!=null) right = right.next;
        while(left!=right){
            if(left.val!=right.val) return false;
        left = left.next;
        right = right.prev;

    }
    return false;
    
}
}
