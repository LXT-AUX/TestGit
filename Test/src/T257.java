import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class T257 {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);
        T257  t257= new T257();
        List<String> res = t257.binaryTreePaths(root);
        System.out.println(res);
    }
    List<String> res = new ArrayList<>();
    List<Integer> list = new ArrayList<>();
    public List<String> binaryTreePaths(TreeNode root) {
        dfs(root);
        return res;
    }
    public void dfs(TreeNode root) {
        list.add(root.val);
        // 叶子节点：生成路径
        if (root.left == null && root.right == null) {
            res.add(
                    list.stream()
                            .map(String::valueOf)
                            .collect(Collectors.joining("->"))
            );
        }
        if (root.left != null) {
            dfs(root.left);
        }
        if (root.right != null) {
            dfs(root.right);
        }
        list.remove(list.size() - 1);  // 回溯：移除当前节点
    }
}
