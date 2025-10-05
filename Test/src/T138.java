import java.util.HashMap;
import java.util.Map;

class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}

public class T138 {
    public static Node copyRandomList(Node head) {
        if (head == null) return null;
        Node newHead = new Node(-1);
        Node current = newHead;
        Node currentHead = head;
        //创建哈希表存复制品,只存值，next和random后来再设置
        Map<Node, Node> map = new HashMap<>();
        while (currentHead != null) {
            Node node = new Node(currentHead.val);
            map.put(currentHead, node);
            currentHead = currentHead.next;
        }
        //从头依次获得每一个复制节点
        currentHead = head;
        while (currentHead != null) {
            //下面三行都是设置变量
            Node newnode = map.get(currentHead);
            newnode.next = map.get(currentHead.next);
            newnode.random = map.get(currentHead.random);
            //从虚拟头结点开始连接每一个复制产生的节点
            current.next = newnode;
            current = current.next;
            //从原链表向后移动
            currentHead = currentHead.next;
        }
        return newHead.next;
    }

    public static void main(String[] args) {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        node1.random = node1;
        node1.next = node2;
        node2.random = node1;
        Node node = copyRandomList(node1);
    }
}
