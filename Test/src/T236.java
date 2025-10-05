import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class T236 {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(10);
        TreeNode p = root.left = new TreeNode(5);
        root.right = new TreeNode(-3);
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(2);
        TreeNode q = root.right.right = new TreeNode(11);
        root.left.left.left = new TreeNode(3);
        root.left.left.right = new TreeNode(-2);
        root.left.right.right = new TreeNode(1);
        System.out.println(new T236().lowestCommonAncestor(root, p, q).val);
    }
    //创建一个列表保存p的父节点
    List<Integer> list_p = new ArrayList<>();
    //创建一个列表保存q的父节点
    List<Integer> list_q = new ArrayList<>();
    //创建一个列表保存p和q的公共父节点
    List<Integer> list = new ArrayList<>();
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return null;
        }
        list_p = path(root, p);
        list_q = path(root, q);
        int i = 0;
        while (i < list_p.size() && i < list_q.size()) {
            if (Objects.equals(list_p.get(i), list_q.get(i))) {
                list.add(list_p.get(i));
            }
            i++;
        }
        return new TreeNode(list.getLast());

    }
    public List<Integer> path(TreeNode root, TreeNode target) {
        List<Integer> path = new ArrayList<>();
        if (root == null) {
            return path;
        }
        if (root == target) {
            path.add(root.val);
            return path;
        }
        List<Integer> leftPath = path(root.left, target);
        if (!leftPath.isEmpty()) {
            leftPath.addFirst(root.val);
            return leftPath;
        }
        List<Integer> rightPath = path(root.right, target);
        if (!rightPath.isEmpty()) {
            rightPath.addFirst(root.val);
            return rightPath;
        }
        return path;
    }
}
