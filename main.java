import java.util.* ;
 class Node{
     int val; 
     Node next; 
     Node prev;
}
public class main{ 
    static void printForword(Node head){
        Node temp = head ;
        while(temp != null){
            System.out.println(temp.val + "<->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    static void printBackward(Node head){
        Node tail = null ;
        Node temp = head ;
        while(temp != null){
            temp = temp.next ;
            tail = temp ;
        }
        Node temp1 = tail ;
        while (temp1 != null) {
            System.out.println(temp1.val + "<->");
            temp1 = temp1.prev;
        }
        System.out.println("null");
    }

    public static void main(String[]args){
        //System.out.println("Hello, World");
        Node head = null , prev = null;
        for (int i = 1 ; i <= 5 ; i++){
            //create a node
            Node newNode = new Node();
            newNode.next = null ; newNode.prev = null ;
            newNode.val = i * 10 ;
            //if the head is null make curr node as the head
            if(head == null) head = newNode ;
            newNode.prev = prev ;
            if(prev != null) prev.next = newNode ;
            prev = newNode ;
        }
        printForword(head);
    }
}