import java.util.ArrayList;
import java.util.Collections;

public class T3 {
    public static void main(String[] args) {
        String s = "dvdfg";
        System.out.println(lengthOfLongestSubstring1(s));
    }

    public static int lengthOfLongestSubstring(String s) {
        int dp = 0, ans = 0;
        ArrayList<Integer> last = new ArrayList<>(Collections.nCopies(128, -1));
        for (int i = 0; i < s.length(); ++i) {
            int ch = s.charAt(i);
            dp = Math.min(dp + 1, i - last.get(ch));
            last.set(ch, i);
            ans = Math.max(dp, ans);
        }
        return ans;
    }

    public static int lengthOfLongestSubstring1(String s) {
        int left = 0, length = 0, max = 0;
        for (int right = 0; right < s.length(); right++) {
            for (int k = left; k < right; k++) {
                if (s.charAt(k) == s.charAt(right)) {
                    left = k + 1;
                    length = right - left;
                    break;
                }
            }
            length++;
            if (max < length) max = length;
        }
        return max;
    }

}
