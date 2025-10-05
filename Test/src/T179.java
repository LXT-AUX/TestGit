import java.util.Arrays;
import java.util.Comparator;

public class T179 {
    public String largestNumber(int[] nums) {
        String[] str = new String[nums.length];
        //将int数组转换为String数组
        for (int i = 0; i < nums.length; i++) {
            str[i] = String.valueOf(nums[i]);
        }
        //对String数组进行排序
        Arrays.sort(str, new Comparator<String>() {
            @Override
            //比较两个数字加起来谁大，o1是要插入的元素，o2是有序元素，如果o1 + o2比o2 + o1小
            //则返回正数将其排在后面
            public int compare(String o1, String o2) {
                return (o2 + o1).compareTo(o1 + o2);
            }
        });
        StringBuilder sb = new StringBuilder();
        for (String s : str) {
            sb.append(s);
        }
        return (!sb.toString().startsWith("0")) ? sb.toString() : "0";
    }
}
