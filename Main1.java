
import java.util.Scanner;

class Node {
    int val;
    Node prev;
    Node next;

    Node(int val) {
        this.val = val;
        prev = null;
        next = null;
    }
}

public class Main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = new Node(sc.nextInt());
        Node temp = head;

        for (int i = 1; i < n; i++) {
            Node newNode = new Node(sc.nextInt());

            temp.next = newNode;
            newNode.prev = temp;
            temp = newNode;
        }

        int X = sc.nextInt();
        int P = sc.nextInt();

        temp = head;

        for (int i = 0; i < P; i++) {
            temp = temp.next;
        }

        Node curr = new Node(X);
        Node nextNode = temp.next;

        curr.prev = temp;
        curr.next = nextNode;
        temp.next = curr;

        if (nextNode != null) {
            nextNode.prev = curr;
        }

        temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }

        System.out.println();

        temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
    }
}
