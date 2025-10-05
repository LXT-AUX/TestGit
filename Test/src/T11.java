import javax.swing.tree.TreeNode;

public class T11 {
    public static void main(String[] args) {
        int[] nums = {10, 3, 3, 4, 5, 6, 7, 4, 2, 1};
        System.out.println(maxArea(nums));
    }
    public static int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int res = 0;
        while (left < right) {
            res = Math.max(res, Math.min(height[left], height[right]) * (right - left));
            if (height[left] < height[right]) {
                left++;
            }else {
                right--;
            }
        }
        return res;
    }
}
