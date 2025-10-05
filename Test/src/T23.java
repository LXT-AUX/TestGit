import java.util.Arrays;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class T23 {
    public static void main(String[] args) {
    }
    public static ListNode mergeKLists(ListNode[] lists) {
        if (lists.length == 0) return null;
        //Arrays.sort(lists, (a, b) -> a.val - b.val);
        int p1 = 0;
        ListNode head = null;
        while (p1 != lists.length) {
            head = merge(head, lists[p1]);
            p1++;
        }
        return head;
    }
    //分治
    public static ListNode mergeKLists1(ListNode[] lists) {
        if (lists.length == 0) return null;
        //获取数组长度
        int len = lists.length;
        //创建队列
        Queue<ListNode> queue = new LinkedList<>();
        for (ListNode list : lists) {
            queue.offer(list);
        }
        while (queue.size() > 1) {
            ListNode p1 = queue.poll();
            ListNode p2 = queue.poll();
            queue.offer(merge(p1,p2));
        }

        return queue.poll();
    }
    //优先队列
    public static ListNode mergeKLists2(ListNode[] lists) {
        if (lists.length == 0) return null;
        //创建优先队列
        PriorityQueue<ListNode> queue = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode list : lists) {
            if (list != null) queue.offer(list);
        }
        ListNode head = new ListNode(0);
        ListNode cur = head;
        while (!queue.isEmpty()) {
            ListNode p = queue.poll();
            cur.next = p;
            cur = cur.next;
            if (p.next != null) queue.offer(p.next);
        }
        return head.next;
    }
    public static ListNode merge(ListNode l1, ListNode l2) {
        if (l1 == null) return l2;
        if (l2 == null) return l1;
        ListNode head = new ListNode(0);
        ListNode cur = head;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                cur.next = l1;
                l1 = l1.next;
            }else {
                cur.next = l2;
                l2 = l2.next;
            }
            cur = cur.next;
        }
        cur.next = l1 == null ? l2 : l1;
        return head.next;
    }
}
