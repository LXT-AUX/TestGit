public class T42 {
    public static void main(String[] args) {

    }
    public int trap(int[] height) {
        int ans = 0;
        //创建两个指针一个指向最左一个指向最右
        int left = 0, right = height.length - 1;
        //创建两个变量分别记录最左和最右的最大值
        int leftMax = 0, rightMax = 0;
        while (left <= right) {
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);
            //如果左边最大值比右边小，则可以确定左边这个桶接水量
            if (leftMax < rightMax) {
                ans += leftMax - height[left];
                left++;
            }else {
                //如果右边最大值比左边小，则可以确定右边这个桶接水量
                ans += rightMax - height[right];
                right--;
            }
        }
        return ans;
    }
}
