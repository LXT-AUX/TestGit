
public class T206 {
    public static void main(String[] args) {

    }
    public ListNode reverseList(ListNode head) {
        if (head == null) {
            return null;
        }
        ListNode current = head.next;
        ListNode pre = head;
        while(current!=null) {
           ListNode next = current.next;
           current.next = pre;
           pre = current;
           current = next;
        }
        head.next = null;
        return pre;
    }
}
