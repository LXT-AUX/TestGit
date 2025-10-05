public class T222 {
    public int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int right = 0;
        int left = 0;
        //计算最左边和最右边高度是否一致
        TreeNode left_node = root.left;
        TreeNode right_node = root.right;
        while (left_node != null ) {
            left++;
            left_node = left_node.left;
        }
        while (right_node != null ) {
            right++;
            right_node = right_node.right;
        }
        if (right == left) {
            //利用满二叉树求结点公式，注意高度还要再+1
            return (1 << ++left) - 1;
        }
        //写完终止条件再写单层递归逻辑
        int leftNumber = countNodes(root.left);
        int rightNumber = countNodes(root.right);
        return leftNumber + rightNumber + 1;
    }
}
