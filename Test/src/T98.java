import com.sun.source.tree.Tree;

import java.util.HashMap;
import java.util.Map;

public class T98 {
    public static class TreeNode {
     int val;
     TreeNode left;
     TreeNode right;
     TreeNode() {}
     TreeNode(int val) { this.val = val; }
     TreeNode(int val, TreeNode left, TreeNode right) {
         this.val = val;
         this.left = left;
         this.right = right;
     }
 }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(2);
        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        System.out.println(isValidBST(root));
    }
    //最蠢的方法，递归遍历找左子树的最大值，右子树的最小值
    // 创建hashmap存储
    static HashMap<TreeNode, Integer> map = new HashMap<>();
    static HashMap<TreeNode, Integer> map1 = new HashMap<>();
    public static boolean isValidBST(TreeNode root) {
        if (root == null) {
            return true;
        }
        if ((root.left == null || root.val > maxTreeNodeVal(root.left)) && (root.right == null || root.val < minTreeNodeVal(root.right))) {
            return isValidBST(root.left) && isValidBST(root.right);
        }else {
            return false;
        }
    }

    private static int minTreeNodeVal(TreeNode root) {
        if (root == null) {
            return Integer.MAX_VALUE;
        }
        if (map1.containsKey(root)) {
            return map1.get(root);
        }
        int min = Math.min(root.val, Math.min(minTreeNodeVal(root.left), minTreeNodeVal(root.right)));
        map1.put(root, min);
        return min;
    }

    public static int maxTreeNodeVal(TreeNode root) {
        if (root == null) {
            return Integer.MIN_VALUE;
        }
        if (map.containsKey(root)) {
            return map.get(root);
        }
        int max = Math.max(root.val, Math.max(maxTreeNodeVal(root.left), maxTreeNodeVal(root.right)));
        map.put(root, max);
        return max;
    }
}
