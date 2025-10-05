import java.util.Stack;

public class T232 {
    class MyQueue {
        //创建两个栈
        Stack<Integer> stack1;
        Stack<Integer> stack2;
        public MyQueue() {
            stack1 = new Stack<>();
            stack2 = new Stack<>();
        }

        public void push(int x) {
            //往Stack1中添加元素
            stack1.push(x);
        }

        public int pop() {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
            int res = stack2.pop();
            //得到结果后再将stack2的元素压入stack1
            while (!stack2.isEmpty()) {
                stack1.push(stack2.pop());
            }
            return res;
        }

        public int peek() {
           //是队列，队列顶上元素是stack1的栈底元素
           while (!stack1.isEmpty()) {
               stack2.push(stack1.pop());
           }
           int res = stack2.peek();
           while (!stack2.isEmpty()) {
               stack1.push(stack2.pop());
           }
           return res;
        }

        public boolean empty() {
        return stack1.isEmpty();
        }
    }
}
