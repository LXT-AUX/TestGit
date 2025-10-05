import java.util.ArrayList;
import java.util.List;

public class T155 {
    public static void main(String[] args) {

    }
    class MinStack {
        //创建一个list用来模拟栈,里面既存数据也存当前最小值
        List<int[]> list;
        public MinStack() {
            list = new ArrayList<>();
        }

        public void push(int val) {
            if(list.isEmpty()){
                list.add(new int[]{val,val});
            }else {
                list.add(new int[]{val,Math.min(list.getLast()[1],val)});
            }
        }

        public void pop() {
            list.removeLast();
        }

        public int top() {
            return list.getLast()[0];
        }

        public int getMin() {
            return list.getLast()[1];
        }
    }
}
