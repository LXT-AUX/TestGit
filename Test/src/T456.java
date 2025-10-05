import java.util.Arrays;

public class T456 {
    public static void main(String[] args) {
        int[][] points = {{-2147483646, -2147483645}, {2147483646, 2147483647}};
        System.out.println(findMinArrowShots(points));
    }
    //其实不需要记录左侧位置，关键的位置判断只涉及了position的右区间，且只有不能与下一个气球合并时候
    //才需要更新position的右区间，可以合并的情况下右侧区间一直没变，所以可以简化为只记录position的右区间
    public static int findMinArrowShots(int[][] points) {
        //先排序,按照起始点位置排序
        Arrays.sort(points, (o1, o2) -> Long.compare(o1[1], o2[1]));
        int n = points.length;
        //默认答案为n
        int res = n;
        //position代表最适合射出的位置
        Long[] position = {Long.MIN_VALUE, Long.MIN_VALUE};
        //从左到右合并point
        for (int i = 0; i < n; i++) {
            //重复缩小position的范围
            while (i < n && position[1] >= points[i][0]) {
                //重叠区域增大起始位置
                position[0] = (long) points[i][0];
                //每缩小一次res--
                res--;
                i++;
            }
            if (i < n && position[1] < points[i][0]) {
                //更新position
                position[0] = (long) points[i][0];
                position[1] = (long) points[i][1];
            }
        }
        return res;
    }
    public static int findMinArrowShots1(int[][] points) {
        if (points.length == 0) {
            return 0;
        }
        // 按照每个气球的结束位置进行排序
        Arrays.sort(points, (o1, o2) -> Integer.compare(o1[1], o2[1]));
        int arrows = 1;
        int arrowPos = points[0][1];
        for (int i = 1; i < points.length; i++) {
            if (points[i][0] > arrowPos) {
                // 如果当前气球的起始位置大于箭的位置，需要多射一支箭
                arrows++;
                // 更新箭的位置为当前气球的结束位置
                arrowPos = points[i][1];
            }
        }
        return arrows;
    }
}
