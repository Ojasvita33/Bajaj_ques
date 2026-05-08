public class MergeTwoSortedLists {
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;
        
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;
        }
        
        current.next = list1 == null ? list2 : list1;
        return dummy.next;
    }
    public static void main(String[] args) {
        ListNode list1 = new MergeTwoSortedLists().new ListNode(1);
        list1.next = new MergeTwoSortedLists().new ListNode(2);
        list1.next.next = new MergeTwoSortedLists().new ListNode(4);

        ListNode list2 = new MergeTwoSortedLists().new ListNode(1);
        list2.next = new MergeTwoSortedLists().new ListNode(3);
        list2.next.next = new MergeTwoSortedLists().new ListNode(4);

        ListNode mergedList = mergeTwoLists(list1, list2);
        
        // Print merged list
        while (mergedList != null) {
            System.out.print(mergedList.val + " ");
            mergedList = mergedList.next;
        }
    }

}
