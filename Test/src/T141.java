import java.util.ArrayList;
import java.util.HashSet;

public class T141 {
    public static void main(String[] args) {

    }
    public boolean hasCycle(ListNode head) {
        if(head == null) return false;
        //创建Arraylist储存到达过的节点
        HashSet<ListNode> list = new HashSet<>();
        while(head != null) {
            if(list.contains(head)) {
                return true;
            }
            list.add(head);
            head = head.next;
        }
        return false;
    }
    public boolean hasCycle2(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        int first = -1;
        while(fast != null && fast.next != null) {
            if (first != -1 && fast == slow) {
                return true;
            }
            first++;
            fast = fast.next.next;
            slow = slow.next;
        }
        return false;
    }
}
