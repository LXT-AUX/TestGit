import java.util.HashSet;

public class T136 {
    public static void main(String[] args) {

    }
    public int singleNumber(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (!set.contains(num)) {
                set.add(num);
            } else {
                //如果包含代表这个数据不是目标答案，删除
                set.remove(num);
            }
        }
        //返回hash表里面唯一的元素
        return set.iterator().next();
    }
    public int singleNumber1(int[] nums) {
        // 初始化结果变量为0
        int ans = 0;
        // 遍历数组中的每一个数字
        for (int num : nums) {
            // 对结果变量进行异或运算
            ans ^= num;
        }
        // 返回只出现一次的数字
        return ans;
    }

}
