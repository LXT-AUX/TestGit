import java.util.ArrayList;
import java.util.List;

public class T118 {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i < numRows; i++) {
            //创建一个子list
            List<Integer> subList = new ArrayList<>(i + 1);
            for(int j = 0; j <= i; j++) {
                if(j == 0 || j == i) {
                    subList.add(1);
                }else {
                    subList.add(res.get(i - 1).get(j - 1) + res.get(i - 1).get(j));
                }
            }
            res.add(subList);
        }
        return res;
    }

    public static void main(String[] args) {
        T118 t118 = new T118();
        System.out.println(t118.generate(5));
    }
}
