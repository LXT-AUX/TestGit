public class T110 {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.right = new TreeNode(2);
        root.right.right = new TreeNode(3);
        System.out.println(isBalanced(root));
    }
    public static boolean isBalanced(TreeNode root) {
        if (root == null) {
            return true;
        }
        int res = maxDepth(root);
        return res != -1;
    }
    //为什么要在求深度时候就顺便判断是否是二叉树呢？因为求深度所得到的信息就足以判断二叉树是否平衡了，像之前的写法重复遍历了时间复杂度高
    public static int maxDepth(TreeNode root) {
        if(root==null) return 0;
        int leftHeight = maxDepth(root.left);
        //-1是个标志位用来标志当前节点是否是二叉平衡树
        if (leftHeight == -1) {
            return -1;
        }
        int rightHeight = maxDepth(root.right);
        if (rightHeight == -1) {
            return -1;
        }
        if (Math.abs(leftHeight - rightHeight) <=1) {
            //返回高度值
            return Math.max(leftHeight, leftHeight) + 1;
        }else {
            return -1;
        }
    }
}
