public class T76 {
    public static void main(String[] args) {
        String s = "banc";
        String t = "abc";
        System.out.println(minWindow(s,t));
    }
    public static String minWindow(String s, String t) {
        // need数组：记录t中每个字符的需求量（负数表示当前窗口中该字符的冗余量）
        int[] need = new int[128];
        for (char c : t.toCharArray()) {
            need[c]++; // 初始化t中字符的需求量
        }

        int l = 0, r = 0;              // 滑动窗口的左右指针
        int count = t.length();        // 总剩余需要匹配的字符数
        int minLen = Integer.MAX_VALUE; // 最小窗口长度
        int startIdx = -1;             // 最小窗口的起始索引

        while (r < s.length()) {
            char c = s.charAt(r);
            // 若当前字符在t中且未被完全覆盖，则减少剩余需匹配数
            if (need[c] > 0) {
                count--;
            }
            need[c]--; // 无论是否在t中，都记录到窗口中（t中字符的需求减少，非t字符变为负）

            // 当窗口已覆盖t的所有字符时，尝试收缩左边界以最小化窗口
            if (count == 0) {
                // 移除非必需字符（即need值<0的字符，可能是冗余的t字符或非t字符）
                while (l <= r && need[s.charAt(l)] < 0) {
                    need[s.charAt(l)]++; // 恢复该字符的需求量
                    l++;                 // 左指针右移
                }

                // 计算当前窗口长度并更新最小值
                int currentLen = r - l + 1;
                if (currentLen < minLen) {
                    minLen = currentLen;
                    startIdx = l;
                }

                // 主动破坏当前窗口的覆盖条件，以便继续寻找下一个可能的窗口
                need[s.charAt(l)]++; // 将左指针字符移出窗口，恢复其需求量
                l++;                 // 左指针右移
                count++;             // 需要重新匹配被移出的字符
            }
            r++; // 右指针持续右移扩展窗口
        }

        return (startIdx == -1) ? "" : s.substring(startIdx, startIdx + minLen);
    }
}
