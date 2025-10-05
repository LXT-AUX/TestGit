import java.util.List;

public class T24 {
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        ListNode node1 = new ListNode(2);
        ListNode node2 = new ListNode(3);
        ListNode node3 = new ListNode(4);
        head.next = node1;
        node1.next = node2;
        node2.next = node3;
        System.out.println(swapPairs(head));

    }
    public static ListNode swapPairs(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode dummy1 = dummy;
        ListNode pre = head;
        ListNode cur = head.next;
        while(true) {
            pre.next = cur.next;
            dummy.next = cur;
            cur.next = pre;
            dummy = pre;
            if(pre.next == null || pre.next.next == null) break;
            cur = pre.next.next;
            pre = pre.next;
        }
        return dummy1.next;
    }
}
