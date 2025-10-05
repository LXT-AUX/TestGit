public class LCR_026 {
    public void reorderList(ListNode head) {
        //得到中间节点
        ListNode mid = middleNode(head);
        ListNode head1 = reverse(mid);
        while (mid != head1) {
            ListNode head_next = head.next;
            ListNode head1_next = head1.next;
            head.next = head1;
            head1.next = head_next;
            head = head_next;
            head1 = head1_next;
        }
    }
    public ListNode middleNode(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public ListNode reverse(ListNode head) {
        ListNode pre = null;
        ListNode current = head;
        while(current != null) {
            ListNode next_node = current.next;
            current.next = pre;
            pre = current;
            current = next_node;
        }
        return pre;
    }
}
