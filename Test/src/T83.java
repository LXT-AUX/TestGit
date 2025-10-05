public class T83 {
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) {
            return head;
        }
        //是否引入虚拟节点看是否要删除头结点，本题可以不需要
        ListNode current = head;
        //判断current的下一个节点是否与自己值相同
        while (current.next != null) {
            ListNode next_node = current.next;
            if(next_node.val == current.val) {
                current.next = next_node.next;
            }else {
                current = current.next;
            }
        }
        return head;
    }
}
