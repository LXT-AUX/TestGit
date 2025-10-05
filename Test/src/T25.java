public class T25 {
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        ListNode node1 = new ListNode(2);
        ListNode node2 = new ListNode(3);
        ListNode node3 = new ListNode(4);
        ListNode node4 = new ListNode(5);
        head.next = node1;
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        ListNode p = reverseKGroup(head, 1);
        while (p != null) {
            System.out.println(p.val);
            p = p.next;
        }

    }
    public static ListNode reverseKGroup(ListNode head, int k) {
        if (head == null) {
            return null;
        }
        //储存起始位置
        ListNode dummy = new ListNode(-1);
        //每一次反转的start和end
        ListNode start = head, end;
        //复制start,意思是记录每一次链表反转后的尾巴
        ListNode startCopy = dummy;
        //每一次反转的末尾的下一个节点
        ListNode endNext = head;
        //计算链表长度
        int length = 0;
        while (head != null) {
            length++;
            head = head.next;
        }
        //计算需要反转的次数
        int n = length / k;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < k - 1; j++) {
                //移动k次到达下个反转链表的尾节点
                endNext = endNext.next;
            }
            //endNext需要比end多移动一次，因为endNext是end的下一个节点，防止反转链表后丢失后续
            end = endNext;
            endNext = end.next;
            //反转链表，start变为反转后链表的尾节点，end变为头结点
            reverseList(start, end);
            //让上一段链表的尾节点指向此次链表的头结点
            startCopy.next = end;
            //更新startCopy，指向本次反转链表的尾节点
            startCopy = start;
            //更新start和end，让他们都指向下一次循环的开始节点
            start = endNext;
        }
        //接上后续无需反转的链表
        startCopy.next = start;
        return dummy.next;
    }
    //反转函数，根据头结点和尾结点反转内部链表
    public static void reverseList(ListNode head, ListNode tail) {
        //记录尾结点的下一个
        ListNode tailNext = tail.next;
        ListNode current = head.next;
        ListNode pre = head;
        //当前结点到尾结点的next时，中断循环
        while(current != tailNext) {
            ListNode next = current.next;
            current.next = pre;
            pre = current;
            current = next;
        }
    }
}
