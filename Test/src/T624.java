import java.util.ArrayList;
import java.util.List;

public class T624 {
    public static void main(String[] args) {
        //创建一个List<List<Integer>> arrays
        List<List<Integer>> arrays = new ArrayList<>();
        //向arrays中添加元素
        List<Integer> a = new ArrayList<>();
        a.add(1);
        a.add(4);
        arrays.add(a);
        List<Integer> b = new ArrayList<>();
        b.add(0);
        b.add(5);
        arrays.add(b);
        System.out.println(maxDistance(arrays));
    }
    //蠢方法
    public static int maxDistance(List<List<Integer>> arrays) {
        arrays.sort((a, b) -> a.getFirst() - b.getFirst());
        int min = arrays.getFirst().getFirst();
        int max = -Integer.MAX_VALUE;
        //遍历arrays
        for (int i = 1; i < arrays.size(); i++) {
            if (arrays.get(i).getLast() > max) {
                max = arrays.get(i).getLast();
            }
        }
        int res1 = max - min;
        int res2 = arrays.get(0).getLast() - arrays.get(1).getFirst();
        return Math.max(res1, res2);
    }
}
