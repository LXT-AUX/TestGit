import java.util.ArrayList;
import java.util.List;

public class T39 {
    public static void main(String[] args) {
        int[] nums = {2,3,6,7};
        T39 t = new T39();
        System.out.println(t.combinationSum(nums,7));
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        //创建list用于递归不同组合
        List<Integer> list = new ArrayList<>();
        //创建res用于存储所有组合
        List<List<Integer>> res = new ArrayList<>();
        //调用递归函数
        dfs(candidates,target,res, list,0);
        //dfs(candidates,target,0,list,res);
        return res;
    }
    public void dfs(int[] candidates,int target,int index,List<Integer> list,List<List<Integer>> res){
       //target是一个变化的值，每加入一个元素将target - 对应元素
       if(target < 0){
           return;
       }else if (target == 0) {
           res.add(new ArrayList<>(list));
       }
       //循环递归所有组合
       for (int i = index; i < candidates.length; i++) {
           list.add(candidates[i]);
           //注意此处的index没有+1表示可以选取重复元素
           dfs(candidates,target - candidates[i],i,list,res);
           list.removeLast();
       }
    }
    public void dfs(int[] candidates, int target, List<List<Integer>> ans, List<Integer> combine, int idx) {
        if (idx == candidates.length) {
            return;
        }
        if (target == 0) {
            ans.add(new ArrayList<Integer>(combine));
            return;
        }
        // 直接跳过
        dfs(candidates, target, ans, combine, idx + 1);
        // 选择当前数
        if (target - candidates[idx] >= 0) {
            combine.add(candidates[idx]);
            dfs(candidates, target - candidates[idx], ans, combine, idx);
            combine.removeLast();
        }
    }
}
