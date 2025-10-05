import java.util.ArrayList;
import java.util.List;

public class T763 {
    public static void main(String[] args) {

    }
    public List<Integer> partitionLabels(String s) {
        int[] last = new int[26];
        int length = s.length();
        for (int i = 0; i < length; i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        List<Integer> partition = new ArrayList<Integer>();
        int start = 0, end = 0;
        for (int i = 0; i < length; i++) {
            //如果在到达某个元素末尾之前，遇到的其他元素的末尾更后面，则需要更新end，如果保留原有end会漏去这一个元素
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                partition.add(end - start + 1);
                start = end + 1;
            }
        }
        return partition;
    }
}
