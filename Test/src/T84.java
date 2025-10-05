import java.util.Deque;
import java.util.LinkedList;

public class T84 {
    public static void main(String[] args) {

    }

    public static int largestRectangleArea(int[] heights) {
        //递增栈
        int max = 0;
        //创建栈，存储高度下标
        //这样创建栈耗时少
        Deque<Integer> stack = new LinkedList<Integer>();
        stack.push(0);
        for (int i = 1; i < heights.length; i++) {
            //将所有大于该高度的下标都出栈
            while (!stack.isEmpty() && heights[i] < heights[stack.peek()]) {
                int index = stack.pop();
                //第i个元素是小于此时的元素的，最左边第一个小于此元素的还在栈中
                //如果去掉这个元素栈空了，代表这个元素是除了当前元素最小的元素，所以width就等于i
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                //计算max并更新
                max = Math.max(max, heights[index] * width);
            }
            stack.push(i);

        }
        //此时如果栈内还有元素需要再计算
        while (!stack.isEmpty()) {
            int index = stack.pop();
            //如果去掉这个元素栈空了，代表这个元素是整个数组最小的元素，所以width就等于heights.length
            int width = stack.isEmpty() ? heights.length : heights.length - stack.peek() - 1;
            max = Math.max(max, heights[index] * width);
        }
        return max;
    }
}
