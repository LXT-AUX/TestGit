import com.sun.source.tree.Tree;

import java.util.Stack;

public class T114 {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.right = new TreeNode(6);
        T114 t114 = new T114();
        t114.flatten1(root);

    }
    public void flatten(TreeNode root) {
        if(root==null)return;
        //创建栈
        Stack<TreeNode> stack=new Stack<>();
        //创建链表
        TreeNode pre=null;
        //将根节点入栈
        stack.push(root);
        while(!stack.isEmpty()){
            TreeNode node=stack.pop();
            if(node.right!=null)stack.push(node.right);
            if(node.left!=null)stack.push(node.left);
            if(pre!=null){
                pre.right=node;
                pre.left=null;
                pre = node;
            }else {
                pre = node;
            }
        }
    }
    public TreeNode pre = null;
    public void flatten1(TreeNode root) {
        if(root==null)return ;
        dfs(root);
    }
    public void dfs(TreeNode root) {
        if (root == null) return;
        TreeNode right = root.right;
        //可以不存
        TreeNode left = root.left;
        if (pre != null) {
            pre.right = root;
            pre.left = null;
        }
        pre = root;
        //前序遍历
        dfs(left);
        dfs(right);
    }
}
