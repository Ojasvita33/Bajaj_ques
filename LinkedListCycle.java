public class LinkedListCycle {
    class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) {
            return false;
        }
        ListNode slow = head;
        ListNode fast = head.next;
        while (slow != fast) {
            if (fast == null || fast.next == null) {
                return false;
            }
            slow = slow.next;
            fast = fast.next.next;
        }
        return true;
    }
    public static void main(String[] args) {
            ListNode head = new LinkedListCycle().new ListNode(1);
            ListNode second = new LinkedListCycle().new ListNode(2);
            ListNode third = new LinkedListCycle().new ListNode(3);
            head.next = second;
            second.next = third;
            third.next = second; 
            System.out.println(hasCycle(head)); 
    }

}
