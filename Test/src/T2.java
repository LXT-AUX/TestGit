import java.util.ArrayList;

public class T2 {
    public static void main(String[] args) {
        ListNode l1 = new ListNode(0);
        ListNode l2 = new ListNode(8);
        ListNode l3 = new ListNode(6);
        l1.next = l2;
        l2.next = l3;
        ListNode l7 = new ListNode(6);
        ListNode l8 = new ListNode(7);
        l7.next = l8;
        ListNode res = addTwoNumbers(l1, l7);
        while (res != null) {
            System.out.println(res.val);
            res = res.next;
        }


    }
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        int carry = 0;
        int sum;
        while (l1 != null || l2 != null) {
            int x = (l1 != null) ? l1.val : 0;
            int y = (l2 != null) ? l2.val : 0;
            sum = (x + y + carry) % 10;
            carry = (x + y + carry) / 10;
            cur.next = new ListNode(sum);
            cur = cur.next;
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }
        if (carry > 0) cur.next = new ListNode(carry);
        return dummy.next;
    }
}
