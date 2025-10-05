import java.util.ArrayList;

public class T148 {
    public static void main(String[] args) {
        ListNode node = new ListNode(4);
        node.next = new ListNode(2);
        node.next.next = new ListNode(1);
        System.out.println(sortList1(node));


    }
    public static ListNode sortList(ListNode head) {
        if(head == null) {
            return null;
        }
        ArrayList<ListNode> list = new ArrayList<>();
        while(head != null) {
            list.add(head);
            head = head.next;
        }
        list.sort((a,b) -> a.val - b.val);
        //遍历ArrayList
        for(int i = 0; i < list.size() - 1; i++) {
            list.get(i).next = list.get(i + 1);
        }
        list.getLast().next = null;
        return list.getFirst();
    }
    //归并排序，将链表分成左右两部分再进行排序和拼接
    public static ListNode sortList1(ListNode head) {
        //首先用快慢指针找中点，如果只有一个元素和null那么肯定有序，执行凭借即可
        if (head == null || head.next == null) {
            return head;
        }
        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode mid = slow.next;
        slow.next = null;
        //产生两个有序列表
        ListNode left = sortList1(head);
        ListNode right = sortList1(mid);
        //凭借有序列表
        return merge(left, right);
    }

    private static ListNode merge(ListNode left, ListNode right) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        //合并两个有序链表
        while (left != null && right != null) {
            if (left.val < right.val) {
                current.next = left;
                left = left.next;
            } else {
                current.next = right;
                right = right.next;
            }
            current = current.next;
        }
        //将剩余的节点接到后面
        if (left != null) {
            current.next = left;
        }
        if (right != null) {
            current.next = right;
        }
        return dummy.next;
    }

}
