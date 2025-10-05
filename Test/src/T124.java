public class T124 {

    public static void main(String[] args) {
        TreeNode root = new TreeNode(-10);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
        System.out.println(maxPathSum(root));

    }
    public static int maxPathSum(TreeNode root) {
        int[] maxSum = new int[1];
        maxSum[0] = Integer.MIN_VALUE;
        findMaxPathSum(root, maxSum);
        return maxSum[0];
    }

    public static int findMaxPathSum(TreeNode node, int[] maxSum) {
        if (node == null) {
            return 0;
        }
        //与0比较是如果左右路径为负值就不加进来了
        int left = Math.max(0, findMaxPathSum(node.left, maxSum));
        int right = Math.max(0, findMaxPathSum(node.right, maxSum));
        int lmr = node.val + left + right;
        //递归内更新最大值
        maxSum[0] = Math.max(maxSum[0], lmr);
        //node.val + Math.max(left, right)这个变量是某一次递归返回值，比如是某一个点的左子节点返回给父节点的最大值就是本节点的val+左右子节点中较大的那个
        return node.val + Math.max(left, right);
    }
}
