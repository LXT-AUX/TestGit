import java.util.SortedMap;

public class T31 {
    public static void main(String[] args) {
        T31 t31 = new T31();
        int[] nums = {1,3,2};
        t31.nextPermutation1(nums);
        for (int i : nums) {
            System.out.print(i + " ");
        }
    }

    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int ans = n - 2;
        //从尾部搜索第一个严格升序列
        while (ans >= 0 && nums[ans] >= nums[ans + 1]) {
            ans--;
        }
        if (ans == -1) {
            //此时代表整个数组降序排列，反转数组即可
            reverse(nums, 0, n - 1);
        } else if (ans >= 0) {
            //找到升序列中比nums[ans]大的最小值
            int index = search(nums, ans);
            //交换升序列中比nums[ans]大的最小值和nums[ans]
            swap(nums, ans, index);
            //对ans+1后的数组元素进行排序
            quickSort(nums, ans + 1, n - 1);
        }
    }
    //交换数组中两个位置的数
    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    //从index+1开始搜索比nums[index]大的最小值
    public int search(int[] nums, int index) {
        int min = nums[index + 1] - nums[index];
        int minIndex = index + 1;
        for (int i = index + 2; i < nums.length; i++) {
            if (nums[i] > nums[index]) {
                if (nums[i] - nums[index] < min) {
                    min = nums[i] - nums[index];
                    minIndex = i;
                }
            }
        }
        return minIndex;
    }
    //反转数组
    public void reverse(int[] nums, int left, int right) {
        while (left < right) {
            swap(nums, left, right);
            left++;
            right--;
        }
    }
    public void quickSort(int[] arr, int left, int right) {
        //递归终点
        if (left >= right) {
            return;
        }
        int basename = arr[left];
        int i = left;
        int j = right;
        while (i < j) {
            //从右向左找到第一个小于等于basename的数
            while (i < j && basename < arr[j]) {
                j--;
            }
            //从左向右找到第一个大于basename的数
            while (i < j && basename >= arr[i]) {
                i++;
            }
            //交换arr[i]和arr[j]
            if (i < j) {
               swap(arr, i, j);
            }
        }
        //交换arr[left]和arr[j]其实是把基准数放到对的位置
        swap(arr, left, j);
        quickSort(arr, left, j - 1);
        quickSort(arr, j + 1, right);
    }
    public void nextPermutation1(int[] nums) {
        int n = nums.length;
        int ans = n - 2;
        //从尾部搜索第一个严格升序列
        while (ans >= 0 && nums[ans] >= nums[ans + 1]) {
            ans--;
        }
        if (ans == -1) {
            //此时代表整个数组降序排列，反转数组即可
            reverse(nums, 0, n - 1);
        } else if (ans >= 0) {
            //因为前面这个循环 while (ans >= 0 && nums[ans] >= nums[ans + 1])
            //已经确定了ans位置是第一个nums[ans] < nums[ans + 1],所以从ans+1开始都是降序排列
            //要找到升序列中比nums[ans]大的最小值只用从尾巴找到第一个即可
            for (int i = n - 1; i > ans; i--) {
                if (nums[i] > nums[ans]) {
                    swap(nums, ans, i);
                    break;
                }
            }
            //把ans位置的数字换到i位置时首先可以确定它后一个元素一定比它小
            //而它前一个数比换他的数字还大所以ans+1后的序列还是降序排列，只需要reverse就升序了
            reverse(nums, ans + 1, n - 1);
        }
    }
}
