import java.util.Deque;
import java.util.LinkedList;


public class T739 {
    public int[] dailyTemperatures(int[] temperatures) {
        //递减栈
        //这样创建栈耗时少
        Deque<Integer> stack = new LinkedList<Integer>();
        //创建数组
        int[] res = new int[temperatures.length];
        stack.push(0);
        //遍历temperatures
        for (int i = 1; i < temperatures.length; i++) {
            int temperature = temperatures[i];
            //如果栈不为空且当前温度大于栈顶温度
            while (!stack.isEmpty() && temperature > temperatures[stack.peek()]) {
                //取出栈顶元素
                int index = stack.pop();
                //给数组赋值
                res[index] = i - index;
            }
            //将当前元素入栈
            stack.push(i);
        }
        //排出栈内所有元素(可以不排，毕竟初始化为0了)
        //如果最后都没出栈说明没遇到比自己大的元素，赋值为0,
        while (!stack.isEmpty()) {
            res[stack.pop()] = 0;
        }
        return res;
    }
}
