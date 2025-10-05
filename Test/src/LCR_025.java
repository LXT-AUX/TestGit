import java.util.ArrayList;
import java.util.List;

public class LCR_025 {
    public static void main(String[] args) {
        ListNode l1 = new ListNode(7);
        l1.next = new ListNode(2);
        l1.next.next = new ListNode(4);
        l1.next.next.next = new ListNode(3);
        ListNode l2 = new ListNode(5);
        l2.next = new ListNode(6);
        l2.next.next = new ListNode(4);
        ListNode listNode = addTwoNumbers1(l1, l2);
        while (listNode != null) {
            System.out.println(listNode.val);
            listNode = listNode.next;
        }

    }

    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummyHead = new ListNode(0);
        ListNode curr = dummyHead;
        //用两个Arraylist储存节点
        List<ListNode> list1 = new ArrayList<>();
        List<ListNode> list2 = new ArrayList<>();
        while (l1 != null) {
            list1.add(l1);
            l1 = l1.next;
        }
        while (l2 != null) {
            list2.add(l2);
            l2 = l2.next;
        }
        int n1 = list1.size() - 1;
        int n2 = list2.size() - 1;
        int sum = 0, carry = 0;
        while (n1 >= 0 || n2 >= 0) {
            int x = n1 >= 0 ? list1.get(n1).val : 0;
            int y = n2 >= 0 ? list2.get(n2).val : 0;
            sum = x + y + carry;
            carry = sum / 10;
            curr.next = new ListNode(sum % 10);
            curr = curr.next;
            //移动指针
            n1--;
            n2--;
        }
        if (carry > 0) {
            curr.next = new ListNode(carry);
        }
        return reverseList(dummyHead.next);

    }
    public static ListNode addTwoNumbers1(ListNode l1, ListNode l2) {
        l1 = reverseList(l1);
        l2 = reverseList(l2);
        return T2.addTwoNumbers(l1, l2);
    }
    public static ListNode reverseList(ListNode head) {
        if (head == null) {
            return head;
        }
        ListNode current = head.next;
        ListNode pre = head;
        while (current != null) {
            ListNode next = current.next;
            current.next = pre;
            pre = current;
            current = next;
        }
        head.next = null;
        return pre;
    }
}
