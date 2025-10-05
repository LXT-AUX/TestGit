import javax.swing.tree.TreeNode;
import java.util.List;

public class T19 {
    public static void main(String[] args) {
        ListNode l1 = new ListNode(1);
        ListNode l2 = new ListNode(2);
        ListNode l3 = new ListNode(3);
        ListNode l4 = new ListNode(4);
        ListNode l5 = new ListNode(5);
        l1.next = l2;
        l2.next = l3;
        l3.next = l4;
        l4.next = l5;
        ListNode listNode = removeNthFromEnd(l1, 2);
        while (listNode != null) {
            System.out.println(listNode.val);
            listNode = listNode.next;
        }

    }
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null) {
            return null;
        }
        //创建虚拟节点
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode dummy2 = dummy;
        //计算链表长度
        int length = 0;
        while ( head != null) {
            length++;
            head = head.next;
        }
        int current = 1;
        while (current < length - n + 1) {
            dummy2 = dummy2.next;
            current++;
        }
        dummy2.next = dummy2.next.next;
        return dummy.next;
    }
    public static ListNode removeNthFromEnd1(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode slow = dummy;
        ListNode fast = dummy;
        for (int i = 0; i < n + 1; i++) {
            fast = fast.next;
        }
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }
}
