public class T75 {
    public static void main(String[] args) {
        int[] nums = {2, 0, 2, 1, 1, 0};
        sortColors(nums);
    }

    public static void sortColors(int[] nums) {
        //第一个指针表示已经排序好的下标
        int sortWell = 0;
        //定义两个指针分别定位1和0
        int toZero = 0;
        int toOne = 0;
        //计算数组长度
        int n = nums.length;
        while (true) {
            //寻找0的下标
            while (toZero < n && nums[toZero] != 0) {
                toZero++;
            }
            //寻找1的小标
            while (toOne < n && nums[toOne] != 1) {
                toOne++;
            }
            //优先对0进行排序
            if (toZero != n) {
                swap(nums, toZero, sortWell);
                toZero++;
                sortWell++;
            } else {
                //0排序完了对1排序
                if (toOne != n) {
                    swap(nums, toOne, sortWell);
                    toOne++;
                    sortWell++;
                } else {
                    //1也排序完了跳出循环即可
                    break;
                }
            }
        }
    }

    public static void swap(int[] nums, int i, int j) {
        T283.swap(nums, i, j);
    }

    public void quickSort(int[] nums, int start, int end) {

    }
}
