import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class T146 {
    //LRU缓存机制
    class LRUCache {
        //创建hash表和双向链表的数据结构
        class DLinkNode {
            int key;
            int value;
            DLinkNode prev;
            DLinkNode next;

            public DLinkNode() {
            }

            public DLinkNode(int _key, int _value) {
                key = _key;
                value = _value;
            }
        }

        //创建双向链表
        private final HashMap<Integer, DLinkNode> cache = new HashMap<Integer, DLinkNode>();
        private int size;
        private final int capacity;
        private final DLinkNode head;
        private final DLinkNode tail;

        public LRUCache(int capacity) {
            this.size = 0;
            this.capacity = capacity;
            //使用伪头部和伪尾部节点
            head = new DLinkNode();
            tail = new DLinkNode();
            head.next = tail;
            tail.prev = head;
        }


        public int get(int key) {
            DLinkNode node = cache.get(key);
            if (node == null) {
                return -1;
            }
            //把node插入到尾结点前面
            adjustNode(node);
            return node.value;
        }

        private void adjustNode(DLinkNode node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            node.prev = tail.prev;
            node.next = tail;
            tail.prev.next = node;
            tail.prev = node;
        }

        public void put(int key, int value) {
            DLinkNode node = cache.get(key);
            //说明没有key，往里面添加key
            if (node == null) {
                DLinkNode newNode = new DLinkNode(key, value);
                if (size == capacity) {
                    //删除头结点
                    DLinkNode headNode = head.next;
                    //hash表删除
                    cache.remove(headNode.key);
                    //双向链表删除
                    head.next = headNode.next;
                    headNode.next.prev = head;
                    //内存中删除此节点
                    headNode = null;
                    //添加新节点
                    cache.put(key, newNode);
                    addNode(newNode);
                }else {
                    cache.put(key, newNode);
                    size++;
                    addNode(newNode);
                }
            }else {
                node.value = value;
                adjustNode(node);
            }
        }

        private void addNode(DLinkNode newNode) {
            newNode.prev = tail.prev;
            newNode.next = tail;
            tail.prev.next = newNode;
            tail.prev = newNode;
        }

    }
    public static void main(String[] args) {
        LRUCache lruCache = new T146().new LRUCache(2);
        lruCache.put(1,1);
        lruCache.put(2,2);
        System.out.println(lruCache.get(1));
        lruCache.put(3,3);
        System.out.println(lruCache.get(2));
        lruCache.put(4,4);
        System.out.println(lruCache.get(1));
        System.out.println(lruCache.get(3));
        System.out.println(lruCache.get(4));

    }
}
