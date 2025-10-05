import java.util.HashMap;

public class T543 {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        System.out.println(new T543().diameterOfBinaryTree1(root));

    }
    //创建hash表储存对应节点的高度
    HashMap<TreeNode,Integer> map = new HashMap<>();
    public int diameterOfBinaryTree(TreeNode root) {
        if(root==null){
            return 0;
        }
        //计算左右子节点的高度
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        //计算当前节点的直径
        int diameterOfRoot = left+right;
        int leftDiameter = diameterOfBinaryTree(root.left);
        int rightDiameter = diameterOfBinaryTree(root.right);
        //比较当前节点，左子结点右子节点的直径，返回最大值
        return Math.max(diameterOfRoot,Math.max(leftDiameter,rightDiameter));
    }
    public int maxDepth(TreeNode root) {
        if(root==null){
            return 0;
        }
        //如果map中含有该节点，直接读取
        int L = maxDepth(root.left);
        int R = maxDepth(root.right);
        if(map.containsKey(root)) {
            return map.get(root);
        }else {
            map.put(root,Math.max(L,R)+1);
        }
        return Math.max(L,R)+1;
    }
    int ans;
    public int diameterOfBinaryTree1(TreeNode root) {
        ans = 0;
        depth(root);
        return ans;
    }
    public int depth(TreeNode node) {
        if (node == null) {
            return 0; // 访问到空节点了，返回0
        }
        int L = depth(node.left); // 左儿子为根的子树的深度
        int R = depth(node.right); // 右儿子为根的子树的深度
        ans = Math.max(ans, L+R); // 计算d_node即L+R+1 并更新ans
        return Math.max(L, R) + 1; // 返回该节点为根的子树的深度
    }
}
