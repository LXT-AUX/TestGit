import java.util.ArrayList;
import java.util.List;

public class T234 {
    public static void main(String[] args) {
        //创建一个链表
        ListNode head = new ListNode(1);
        ListNode node1 = new ListNode(2);
        ListNode node2 = new ListNode(2);
        ListNode node3 = new ListNode(1);
        head.next = node1;
        node1.next = node2;
        node2.next = node3;
        System.out.println(isPalindrome2(head));
    }
    public static boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }
        List<Integer> list = new ArrayList<>();
        ListNode temp = head;
        //遍历head存储值
        while (temp != null) {
            list.add(temp.val);
            temp = temp.next;
        }
        ListNode end = reverseList(head);
        while (end != null) {
            if (end.val != list.removeFirst()) {
                return false;
            }
            end = end.next;
        }
        return true;
    }
    public static ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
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
    public static boolean isPalindrome1(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }
        //创建Arraylist
        List<Integer> list = new ArrayList<>();
        while (head != null) {
            list.add(head.val);
            head = head.next;
        }
        int front = 0;
        int back = list.size() - 1;
        while (front < back) {
            if (!list.get(front).equals(list.get(back))) {
                return false;
            }
            front++;
            back--;
        }
        return true;
    }
    public static ListNode endofFirstHalf(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public static boolean isPalindrome2(ListNode head) {
        if (head == null) {
            return true;
        }
        ListNode firstHalfEnd = endofFirstHalf(head);
        ListNode secondHalfStart = reverseList(firstHalfEnd.next);
        //创建临时变量储存secondHalfStart和head
        ListNode tempHead = head;
        ListNode tempSecond = secondHalfStart;
        while (tempSecond != null) {
            if (tempHead.val != tempSecond.val) {
                return false;
            }
            tempHead = tempHead.next;
            tempSecond = tempSecond.next;
        }
        //还原链表
        firstHalfEnd.next = reverseList(secondHalfStart);
        return true;
    }
}
