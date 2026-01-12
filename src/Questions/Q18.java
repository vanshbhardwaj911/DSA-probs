package Questions;

public class Q18 {
    public static void main(String[] args) {
        Q19.ListNode[] lists = new Q19.ListNode[3];

        lists[0] = new Q19.ListNode(1);
        lists[0].next = new Q19.ListNode(4);
        lists[0].next.next = new Q19.ListNode(5);

        lists[1] = new Q19.ListNode(1);
        lists[1].next = new Q19.ListNode(3);
        lists[1].next.next = new Q19.ListNode(4);

        lists[2] = new Q19.ListNode(2);
        lists[2].next = new Q19.ListNode(6);

        if (lists == null || lists.length == 0) {
            return;
        }

        while (lists.length > 1) {
            int newSize = (lists.length + 1) / 2;
            Q19.ListNode[] merged = new Q19.ListNode[newSize];
            int index = 0;

            for (int i = 0; i < lists.length; i += 2) {
                if (i + 1 == lists.length) {
                    merged[index++] = lists[i];
                    continue;
                }
                Q19.ListNode a = lists[i];
                Q19.ListNode b = lists[i + 1];

                Q19.ListNode dummy = new Q19.ListNode(0);
                Q19.ListNode current = dummy;

                while (a != null && b != null) {
                    if (a.val <= b.val) {
                        current.next = a;
                        a = a.next;
                    } else {
                        current.next = b;
                        b = b.next;
                    }
                    current = current.next;
                }
                current.next = a != null ? a : b;
                merged[index++] = dummy.next;


            }
            lists = merged;
        }
        Q19.ListNode results = lists[0];
        while (results != null) {
            System.out.print(results.val + " ");
            results = results.next;
        }
//        int[] array = Arrays.stream(linkedList).flatMapToInt(Arrays::stream).sorted().toArray();
//
//        for (int i : array) {
//            System.out.print(i + " ");
//        }
    }

    static class ListNode {
        int val;
        Q19.ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }
}
