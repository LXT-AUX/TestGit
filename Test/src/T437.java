import java.util.HashMap;
import java.util.Map;

public class T437 {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(5);
        root.right = new TreeNode(-3);
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(2);
        root.right.right = new TreeNode(11);
        root.left.left.left = new TreeNode(3);
        root.left.left.right = new TreeNode(-2);
        root.left.right.right = new TreeNode(1);
        System.out.println(pathSum(root, 8));
    }

    public int pathSum(TreeNode root, long targetSum) {
        if (root == null) {
            return 0;
        }

        int ret = rootSum(root, targetSum);
        ret += pathSum(root.left, targetSum);
        ret += pathSum(root.right, targetSum);
        return ret;
    }

    public int rootSum(TreeNode root, long targetSum) {
        int ret = 0;

        if (root == null) {
            return 0;
        }
        int val = root.val;
        if (val == targetSum) {
            ret++;
        }

        ret += rootSum(root.left, targetSum - val);
        ret += rootSum(root.right, targetSum - val);
        return ret;
    }
    public static int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> prefix = new HashMap<Long, Integer>();
        prefix.put(0L, 1);
        return dfs(root, prefix, 0, targetSum);
    }

    public static int dfs(TreeNode root, Map<Long, Integer> prefix, long curr, int targetSum) {
        if (root == null) {
            return 0;
        }

        int ret = 0;
        //根节点到当前节点的累加和
        curr += root.val;
        //如果hashmap中出现过curr - targetSum，则说明存在路径，使得路径上的节点和为targetSum
        ret = prefix.getOrDefault(curr - targetSum, 0);
        ////将当前节点加入hashmap中
        prefix.put(curr, prefix.getOrDefault(curr, 0) + 1);
        //递归处理左子节点
        ret += dfs(root.left, prefix, curr, targetSum);
        //递归处理右子节点
        ret += dfs(root.right, prefix, curr, targetSum);
        //回溯，将当前节点从hashmap中移除
        //当前节点处理完左右节点后就已经没有价值了，继续保留反而会干扰右子节点的处理
        prefix.put(curr, prefix.getOrDefault(curr, 0) - 1);

        return ret;
    }
}
