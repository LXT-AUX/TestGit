import java.util.*;

public class T56 {
    public static void main(String[] args) {

    }
    public static int[][] merge(int[][] intervals) {
        if(intervals.length == 0) return new int[0][2];
        Arrays.sort(intervals, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return o1[0] - o2[0];
            }
        });
        //创建arraylist
        ArrayList<int[]> arrayList = new ArrayList<>();
        int index = -1;
        for (int[] interval : intervals) {
            if (index == -1 || interval[0] > arrayList.get(index)[1]) {
                arrayList.add(interval);
                index++;
            }else {
                arrayList.get(index)[1] = Math.max(arrayList.get(index)[1], interval[1]);
            }
        }
        //遍历intervals
        /*int[][] intervals1 = new int[arrayList.size()][2];
        for (int i = 0; i < arrayList.size(); i++) {
            intervals1[i] = arrayList.get(i);
        }
        return intervals1;*/
        //这种更快
        return arrayList.toArray(new int[arrayList.size()][]);
    }
}
