import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class T2506 {
    public static void main(String[] args) {
        //生成测试用例
        String[] words = {"z","ba","aabb","cba"};
        System.out.println(similarPairs1(words));
    }
    //自己的思路，答案有点耗时较长了
    public static int similarPairs(String[] words) {
        int count = 0;
        int[] arr1;
        int[] arr2;
        for (int i = 0; i < words.length; i++) {
            arr1 = generateArray(words[i]);
            for (int j = i + 1; j < words.length; j++) {
                arr2 = generateArray(words[j]);
                if (Arrays.equals(arr1, arr2)) {
                    count++;
                }
            }
        }
        return count;
    }

    public static int[] generateArray(String words) {
        //创建一个大小为26的数组记录字符是否出现
        int[] arr = new int[26];
        //遍历words
        for (int i = 0; i < words.length(); i++) {
            //将字符转换为ASCII码
            int num = words.charAt(i) - 'a';
            //将对应的数组元素设置为1
            arr[num] = 1;
        }
        return arr;
    }
    //官解
    public static int similarPairs1(String[] words) {
        int res = 0;
        //创建一个map，键为字符串中字符状态，值为该状态出现次数
        Map<Integer, Integer> cnt = new HashMap<Integer, Integer>();
        for (String word : words) {
            int state = 0;
            int length = word.length();
            for (int i = 0; i < length; i++) {
                char c = word.charAt(i);
                //和我的思路类似我用的数组，它直接用有32位的int值表示字符状态
                state |= 1 << (c - 'a');
            }
            //查询状态是否存在，存在就让结果叠加对应键值
            res += cnt.getOrDefault(state, 0);
            //将状态存入map中，让对应键值加一
            cnt.put(state, cnt.getOrDefault(state, 0) + 1);
        }
        return res;
    }

}
