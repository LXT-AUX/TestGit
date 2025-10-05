import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class T225 {
    class MyStack {
        //思路和队列模拟栈一样的
        private Queue<Integer> queue1;
        private Queue<Integer> queue2;

        public MyStack() {
            queue1 = new LinkedList<>();
            queue2 = new LinkedList<>();
        }

        public void push(int x) {
            queue1.offer(x);
        }

        public int pop() {
            //将队列1pop至只剩一个元素
            while (queue1.size() > 1) {
                queue2.offer(queue1.poll());
            }
            //剩下的元素就是最近加入的元素
            int res = queue1.poll();
            //出队列再进队列并不会改变其他元素的先后顺序，此时只需要交换两个队列即可
            Queue<Integer> temp = queue1;
            queue1 = queue2;
            queue2 = temp;
            return res;
        }

        public int top() {
            while(queue1.size() > 1) {
                queue2.offer(queue1.poll());
            }
            int res = queue1.poll();
            queue2.offer(res);
            Queue<Integer> temp = queue1;
            queue1 = queue2;
            queue2 = temp;
            return res;
        }

        public boolean empty() {
            return queue1.isEmpty();
        }
    }
}
