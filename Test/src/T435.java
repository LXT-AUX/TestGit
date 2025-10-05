import java.util.Arrays;

public class T435 {
    public int eraseOverlapIntervals(int[][] intervals) {
        //升序排序
        Arrays.sort(intervals, (o1, o2) -> {
            //优先按第一个位置升序，若相同，按第二个数字升序
            if (o2[0] - o1[0] == 0) {
                return o1[1] - o2[1];
            }else {
                return o1[0] - o2[0];
            }
        });
        int[] position = intervals[0];
        int res = 0;
        for (int i = 1; i < intervals.length; i++) {
            //如果重叠，移除结束最晚的元素，为后序留更多空间
            if (position[1] > intervals[i][0] && position[0] <= intervals[i][0]) {
                res++;
                if (position[1] > intervals[i][1]) {
                    position = intervals[i];
                }
            }else {
                //无重叠正常更新
                position = intervals[i];
            }
        }
        return res;
    }
}
