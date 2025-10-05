import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class T18 {
    public static void main(String[] args) {
        int[] nums = {2, 2, 2, 2, 2};
        int target = 8;
        List<List<Integer>> res = new T18().fourSum(nums, target);
        System.out.println(res);
    }


    public List<List<Integer>> fourSum(int[] nums, int target) {
       if (nums == null || nums.length < 4) {
            return new ArrayList<>();
       }
       //数组排序
       Arrays.sort(nums);
       //结果集
       List<List<Integer>> res = new ArrayList<>();
       //确定最小的位置
       for (int i = 0; i < nums.length - 3; i++) {
           //减枝,如果当前值已经大于0并且大于目标值，跳过
           if(nums[i] > 0 && nums[i] > target) {
               break;
           }
           //去重
           if(i > 0 && nums[i] == nums[i - 1]) {
               continue;
           }
           for (int j = i + 1; j < nums.length - 2; j++) {
               //减枝
               if(nums[i] + nums[j] > target && nums[j] > 0) {
                   break;
               }
               //去重，
               if(j > i + 1 && nums[j] == nums[j - 1]) {
                   continue;
               }
               int left = j + 1;
               int right = nums.length - 1;
               while (left < right) {
                   //四数之和
                   int sum = nums[i] + nums[j] + nums[left] + nums[right];
                   if(sum == target) {
                       res.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                       //去重
                       while (left < right && nums[left] == nums[left + 1]) {
                           left++;
                       }
                       while (left < right && nums[right] == nums[right - 1]) {
                           right--;
                       }
                       //将指针从重复的数字上移开
                       left++;
                       right--;
                   }else if (sum < target) {
                       left++;
                   }else {
                       right--;
                   }
               }
           }
       }
       return res;
    }
}
