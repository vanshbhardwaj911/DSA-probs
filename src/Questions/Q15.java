package Questions;

public class Q15 {
    public static void main(String[] args) {

        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        ListNode prev = null;
        ListNode temp = null;
        ListNode current = head;

        while (current != null) {
            temp = current;
            current = current.next;
            temp.next = prev;
            prev = temp;
        }

        head = prev;


        ListNode iter = head;
        while (iter != null) {
            System.out.print(iter.val + "->");
            iter = iter.next;
        }
        System.out.println("null");


    }

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }
}
