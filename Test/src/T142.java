import java.util.HashSet;

public class T142 {
    public static void main(String[] args) {
        //创建环形列表
        ListNode head = new ListNode(3);
        ListNode node1 = new ListNode(2);
        ListNode node2 = new ListNode(0);
        ListNode node3 = new ListNode(-4);
        head.next = node1;
        node1.next = node2;
        node2.next = node3;
        node3.next = node1;
        T142 t142 = new T142();
        ListNode listNode = t142.detectCycle1(head);
        System.out.println(listNode.val);

    }
    //hash表没思维量
    public ListNode detectCycle(ListNode head) {
        if(head == null) {
            return null;
        }
        //创建Arraylist储存到达过的节点
        HashSet<ListNode> list = new HashSet<>();
        while(head != null) {
            if(list.contains(head)) {
                return head;
            }
            list.add(head);
            head = head.next;
        }
        return null;
    }
    //双指针
    public ListNode detectCycle1(ListNode head) {
        if(head == null) return null;
        ListNode fast = head;
        ListNode slow = head;
        while(fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if(fast == slow) {
                fast = head;
                while (fast != slow) {
                    fast = fast.next;
                    slow = slow.next;
                }
                return fast;
            }
        }
        return null;
    }
    //双指针
    public ListNode detectCycle2(ListNode head) {
        if(head == null) return null;
        ListNode fast = head;
        ListNode slow = head;
        while(true) {
            if(fast == null || fast.next == null) return null;
            fast = fast.next.next;
            slow = slow.next;
            if(fast == slow) {
                fast = head;
                break;
            }
        }
        while (fast != slow) {
            fast = fast.next;
            slow = slow.next;
        }
        return fast;
    }
}
