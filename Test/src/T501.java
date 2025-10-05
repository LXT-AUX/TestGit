import java.util.ArrayList;
import java.util.List;

public class T501 {
    public static void main(String[] args) {
        T501 t501 = new T501();
        TreeNode root = new TreeNode(2);
        root.left = new TreeNode(1);
        root.left.right = new TreeNode(2);
        root.left.right.left = new TreeNode(1);
        root.left.right.left.right = new TreeNode(2);
        int[] ints = t501.findMode(root);
        for (int anInt : ints) {
            System.out.print(anInt + " ");
        }
    }
    //count用来统计次数，相同就自增1，不同就重置为1
    //maxCount用来记录最大次数
    int maxCount = 1;
    int count = 1;
    //创建一个容器保留结果
    TreeNode pre = null;
    List<Integer> list = new ArrayList<>();
    public int[] findMode(TreeNode root) {
        dfs(root);
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
    public void dfs(TreeNode root) {
        if (root == null) {
            return;
        }
        dfs(root.left);
        if (pre != null) {
            if (pre.val == root.val) {
                count++;
            }else {
                //count重新设置为1
                count = 1;
            }
        }
        if (count == maxCount) {
            //直接添加不用清空
            list.add(root.val);
        }
        if (count > maxCount) {
            maxCount = count;
            //移除list所有元素
            list.clear();
            //添加当前元素
            list.add(root.val);
        }
        pre = root;
        dfs(root.right);
    }
}
