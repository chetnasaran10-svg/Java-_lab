
import java.util.Scanner;

public class Main8{

    static class Node {
        int val;
        Node prev;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < N; i++) {
            Node newNode = new Node(sc.nextInt());

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        Node left = head;
        Node right = tail;

        boolean isPalindrome = true;

        for (int i = 0; i < N / 2; i++) {
            if (left.val != right.val) {
                isPalindrome = false;
                break;
            }

            left = left.next;
            right = right.prev;
        }

        if (isPalindrome) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
