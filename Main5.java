import java.util.Scanner;

public class Main5{

    static class Node {
        int val;
        Node prev, next;

        Node(int val) {
            this.val = val;
        }
    }

    static Node reverseDLL(Node head) {
        Node curr = head, prevNode = null;

        while (curr != null) {
            if (curr.next == null) {
                head = curr;
            }

            Node nextNode = curr.next;

            curr.next = prevNode;
            curr.prev = nextNode;

            prevNode = curr;
            curr = nextNode;
        }

        return head;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        Node head = null, tail = null;

        for (int i = 0; i < N; i++) {
            int val = sc.nextInt();
            Node newNode = new Node(val);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        head = reverseDLL(head);

        Node temp = head;

        // Forward traversal
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }

        System.out.println();

        // Backward traversal
        temp = head;

        while (temp != null && temp.next != null) {
            temp = temp.next;
        }

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
    }
}