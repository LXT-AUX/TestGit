import java.util.*;

public class T230 {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.left.left.left = new TreeNode(1);
        new LevelOrderTraversal().levelOrder(root);

    }

    public int kthSmallest(TreeNode root, int k) {
        //利用栈中序遍历
        Stack<TreeNode> stack = new Stack<>();
        while (root != null || !stack.isEmpty()) {
            while (root != null) {
                stack.push(root);
                root = root.left;
            }
            root = stack.pop();
            k--;
            if (k == 0) {
                return root.val;
            } else {
                root = root.right;
            }
        }
        return -1;
    }

    static HashMap<TreeNode, Integer> map = new HashMap<>();

    public static int kthSmallest1(TreeNode root, int k) {
        if (root == null) {
            return -1;
        }
        int leftCount = countTreeNode(root.left);
        if (leftCount + 1 == k) {
            return root.val;
        } else if (leftCount + 1 < k) {
            return kthSmallest1(root.right, k - leftCount - 1);
        } else {
            return kthSmallest1(root.left, k);
        }
    }

    public static int countTreeNode(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int num = countTreeNode(root.left) + countTreeNode(root.right) + 1;
        if (!map.containsKey(root)) {
            map.put(root, num);
        } else {
            return map.get(root);
        }
        return num;
    }
    public static class LevelOrderTraversal {
        public void levelOrder(TreeNode root) {
            if (root == null) {
                return;
            }

            // 创建一个队列来存储节点
            Queue<TreeNode> queue = new LinkedList<>();
            queue.offer(root);

            while (!queue.isEmpty()) {
                // 从队列中取出一个节点
                TreeNode node = queue.poll();
                System.out.print(node.val + " ");

                // 将节点的左子节点加入队列
                if (node.left != null) {
                    queue.offer(node.left);
                }
                // 将节点的右子节点加入队列
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
        }
    }
}