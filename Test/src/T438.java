import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class T438 {
    public static void main(String[] args) {
        String s = "cbaebabacd";
        String p = "abc";
        List<Integer> list = findAnagrams1(s, p);
        System.out.println(list);

    }
    public static List<Integer> findAnagrams(String s, String p) {
        List<Integer> list = new ArrayList<>();
        int length = p.length();
        if (s.length() < length) {
            return list;
        }
        //对p排序
        char[] chars = p.toCharArray();
        Arrays.sort(chars);
        for (int i = 0; i <= s.length() - length; i++) {
            if (isAnagram(s.substring(i, i + length),chars)) {
                list.add(i);
            }

        }
        return list;
    }
    public static boolean isAnagram(String s, char[] p) {
        //对s排序
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        return Arrays.equals(chars, p);
    }
    public static List<Integer> findAnagrams1(String s, String p) {
            int sLen = s.length(), pLen = p.length();
            if (sLen < pLen) {
                return new ArrayList<Integer>();
            }
            List<Integer> ans = new ArrayList<Integer>();
            int[] sCount = new int[26];
            int[] pCount = new int[26];
            for (int i = 0; i < pLen; ++i) {
                ++sCount[s.charAt(i) - 'a'];
                ++pCount[p.charAt(i) - 'a'];
            }

            if (Arrays.equals(sCount, pCount)) {
                ans.add(0);
            }

            for (int i = 0; i < sLen - pLen; ++i) {
                --sCount[s.charAt(i) - 'a'];
                ++sCount[s.charAt(i + pLen) - 'a'];

                if (Arrays.equals(sCount, pCount)) {
                    ans.add(i + 1);
                }
            }

            return ans;
        }
}
