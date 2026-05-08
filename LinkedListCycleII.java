public class LinkedListCycleII {
    class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode detectCycle(ListNode head) {
        ListNode slow = head, fast = head;
        boolean hasCycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                hasCycle = true;
                break;
            }
        }
        if (!hasCycle) return null;
        slow = head;
        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }
    public static void main(String[] args) {
            ListNode head = new LinkedListCycleII().new ListNode(1);
            ListNode second = new LinkedListCycleII().new ListNode(2);
            ListNode third = new LinkedListCycleII().new ListNode(3);
            head.next = second;
            second.next = third;
            third.next = second; 
            ListNode cycleStart = detectCycle(head);
            if (cycleStart != null) {
                System.out.println("Cycle starts at node with value: " + cycleStart.val);
            } else {
                System.out.println("No cycle detected.");
            }
    }

}
