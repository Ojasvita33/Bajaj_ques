public class MiddleOfLinkedList {
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public static ListNode middleNode(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public static void main(String[] args) {
        ListNode head = new MiddleOfLinkedList().new ListNode(1);
        head.next = new MiddleOfLinkedList().new ListNode(2);
        head.next.next = new MiddleOfLinkedList().new ListNode(3);
        head.next.next.next = new MiddleOfLinkedList().new ListNode(4);
        head.next.next.next.next = new MiddleOfLinkedList().new ListNode(5);

        ListNode middle = middleNode(head);
        System.out.println("Middle node value: " + middle.val);
    }

}
