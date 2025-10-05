public class T82 {
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) {
            return head;
        }
        //需要删除头结点，引入虚拟节点
        ListNode dummy = new ListNode(400, head);
        ListNode cur = dummy;
        while (cur.next != null && cur.next.next != null) {
            //记录前驱结点后结点的val值
            int val = cur.next.val;
            //如果下一个节点的值和当前节点值一样，循环删去所有节点(可能有多个)
            if (cur.next.next.val == val) {
                while(cur.next != null && cur.next.val == val) {
                    //删除current.next节点
                    cur.next = cur.next.next;
                }
            }else {
                //否则前进一步
                cur = cur.next;
            }
        }
        return dummy.next;
    }
}
