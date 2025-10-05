public class T938 {
    public static void main(String[] args) {
    }
    public int rangeSumBST(TreeNode root, int low, int high) {
        if (root == null) {
            return 0;
        }
        if (root.val <= high && root.val >= low) {
            return root.val + rangeSumBST(root.left, low, high) + rangeSumBST(root.right, low, high);
        }else if(root.val < low) {
            return rangeSumBST(root.right, low, high);
        }else {
            return rangeSumBST(root.left, low, high);
        }
    }

}
