import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class T199 {
    public static void main(String[] args) {

    }
    public List<Integer> rightSideView(TreeNode root) {
        //创建队列
        Queue<TreeNode> queue = new LinkedList<>();
        //将根节点加入队列
        queue.offer(root);
        List<Integer> list = new LinkedList<>();
        if(root == null) return list;
        while (!queue.isEmpty()){
            int size = queue.size();
            //将队列的第一个元素添加进结果
            list.add(queue.peek().val);
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (node.right != null) {
                    queue.offer(node.right);
                }
                if (node.left != null) {
                    queue.offer(node.left);
                }
            }
        }
        return list;
    }
}
