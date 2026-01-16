package Questions;

public class Q16 {
    public static void main(String[] args) {
        ListNode1 head = new ListNode1(3);
        head.next = new ListNode1(2);
        head.next.next = new ListNode1(0);
        head.next.next.next = new ListNode1(-4);
        head.next.next.next.next = head.next;

        ListNode1 fast = head;
        ListNode1 slow = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            if (fast == slow) {
                System.out.println("True");
                break;
            }
        }
        System.out.println("False");

        ListNode1 iter = head;
        while (iter != null) {
            System.out.print(iter.val + "->");
            iter = iter.next;
        }
        System.out.println("null");
    }

    static class ListNode1 {
        int val;
        ListNode1 next;

        ListNode1() {
        }

        ListNode1(int val) {
            this.val = val;
            this.next = null;
        }

        ListNode1(int val, ListNode1 next) {
            this.val = val;
            this.next = next;
        }
    }

}
