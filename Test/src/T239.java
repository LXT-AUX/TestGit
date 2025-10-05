import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

public class T239 {
    public static void main(String[] args) {
        //生成数组[1,3,-1,-3,5,3,6,7]
        int[] nums = {1,3,-1,-3,5,3,6,7};
        //调用函数，输出结果
        int[] res = maxSlidingWindow(nums, 3);
        System.out.println(Arrays.toString(res));
    }
    public static int[] maxSlidingWindow(int[] nums, int k) {
        if(nums.length == 0 || k == 0) return new int[0];
        Deque<Integer> deque = new LinkedList<>();
        int[] res = new int[nums.length - k + 1];
        //First表示头部，是先放进来的元素，Last表示尾部，是最近放进来的元素
        // 未形成窗口,刚开始的三个元素递减排列，保证最大值在数组末尾
        for(int i = 0; i < k; i++) {
            while(!deque.isEmpty() && deque.peekLast() < nums[i])
                deque.removeLast();
            deque.addLast(nums[i]);
        }
        //第一个k窗口的最大值
        res[0] = deque.peekFirst();
        // 形成窗口后
        for(int i = k; i < nums.length; i++) {
            //队列最多只能装k个元素，当队列中头部的第一个元素是i - k，要进来的元素是i，此时队列中刚好k个元素，要移除头部的第一个元素了
            if(deque.peekFirst() == nums[i - k])
                deque.removeFirst();
            //队列尾部元素小于即将进来的元素，则移除尾部元素,只维护滑块中的最大值并且以降序排列
            while(!deque.isEmpty() && deque.peekLast() < nums[i])
                deque.removeLast();
            deque.addLast(nums[i]);
            //将最大值赋值给res数组，同时第k+1个元素下标为k，对应res中的第二个位置下标为1，故当i等于k是计算出的index应为1，所以index = i - k + 1
            res[i - k + 1] = deque.peekFirst();
        }
        return res;
    }
}
