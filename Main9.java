import java.util.Scanner;

public class Main9 {

    static class Node {
        int val;
        Node prev, next;

        Node(int val) {
            this.val = val;
        }
    }

    static void targetSum(Node head, int target) {

        // Find tail first
        Node tail = head;

        while (tail.next != null) {
            tail = tail.next;
        }

        // Start left from head, right from tail
        Node left = head, right = tail;

        boolean found = false;

        while (left != right && left.prev != right) {

            int sum = left.val + right.val;

            if (sum == target) {
                System.out.println(left.val + " " + right.val);
                found = true;

                left = left.next;
                right = right.prev;
            }
            else if (sum < target) {
                left = left.next;
            }
            else {
                right = right.prev;
            }
        }

        if (!found) {
            System.out.println(-1);
        }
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
            }
            else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int target = sc.nextInt();

        targetSum(head, target);
    }
}