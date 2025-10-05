import java.util.ArrayList;
import java.util.List;

public class T77 {
    //老规矩res保存答案
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> combine(int n, int k) {
        List<Integer> list = new ArrayList<>();
        dfs(n, k, 1, list);
        return res;
    }
    //递归遍历所有组合
    public void dfs(int n, int k, int start,List<Integer> list) {
        if(list.size() == k) {
            //将结果添加进答案
            res.add(new ArrayList(list));
            return;
        }
        //减枝,在n - (k - list.size()) + 1 位置到结尾n共有k - list.size()刚好构成k个元素，超过此位置就不够了无需递归
        for(int i = start; i <= n - (k - list.size()) + 1; i++){
            list.add(i);
            //从start + 1搜索剩余的可能性
            dfs(n, k, i + 1, list);
            //搜索完加上自己的所有可能性后将自己从答案删去
            list.remove(list.size() - 1);
        }
    }
}
