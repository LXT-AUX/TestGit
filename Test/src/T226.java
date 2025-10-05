public class T226 {
    public static void main(String[] args) {

    }
    public TreeNode invertTree(TreeNode root) {
        if(root == null) return null;
        //翻转左子树
        TreeNode left = invertTree(root.left);
        //翻转右子树
        //交换左右子树
        root.left = invertTree(root.right);
        root.right = left;
        return root;
    }
}
