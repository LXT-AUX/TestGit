public class T450 {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.right.left = new TreeNode(6);
        root.right.left.left = new TreeNode(5);
        root.right.right = new TreeNode(8);
        root.right.right.right = new TreeNode(9);
        BinaryTreeDeleteNodeRefactored.deleteNode(root, 7);
    }
    public static TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        TreeNode pre = null;
        TreeNode cur = root;
        boolean isLeft = false;
        while (cur != null) {
            if (cur.val < key) {
                pre = cur;
                cur = cur.right;
                isLeft = false;
            }else if(cur.val > key) {
                pre = cur;
                cur = cur.left;
                isLeft = true;
            }else break;
        }
        //若没找到
        if (cur == null) {
            return root;
        }
        //若cur是叶子结点
        if (cur.left == null && cur.right == null) {
            //考虑删除节点不是根节点
            if (cur != root) {
                if(!isLeft) {
                    pre.right = null;
                }else {
                    pre.left = null;
                }
                return root;
            }
            //如果pre = null，说明只有一个元素删除后直接返回空就行
            return null;
        }else if(cur.left == null || cur.right == null) {
            //如果删除的元素有一半不为空
            if (cur != root) {
                if(!isLeft) {
                    pre.right = cur.left == null? cur.right : cur.left;
                }else {
                    pre.left = cur.left == null? cur.right : cur.left;
                }
                return root;
            }
            //如果要删除的就是第一个
            return root.left == null? root.right : root.left;
        }else {
            if (cur != root) {
                //先让pre接上左子树或者右子树
                if(!isLeft) {
                    pre.right = cur.right;
                    TreeNode findLeft = pre.right;
                    //寻找右子树的最左段的值
                    while(findLeft.left != null) {
                        findLeft = findLeft.left;
                    }
                    findLeft.left = cur.left;
                }else {
                    pre.left = cur.left;
                    TreeNode findRight = pre.left;
                    while(findRight.right != null) {
                        findRight = findRight.right;
                    }
                    findRight.right = cur.right;
                }
                return root;
            }
            //如果要删除的就是第一个
            TreeNode findLeft = root.right;
            //寻找右子树的最左段的值
            while(findLeft.left != null) {
                findLeft = findLeft.left;
            }
            findLeft.left = root.left;
            return root.right;
        }
    }
    //ai重构的代码
    public static class BinaryTreeDeleteNodeRefactored {
        public static TreeNode deleteNode(TreeNode root, int key) {
            if (root == null) {
                return null;
            }
            TreeNode pre = null;
            TreeNode cur = root;
            boolean isLeft = false;
            // 查找要删除的节点
            while (cur != null && cur.val != key) {
                pre = cur;
                if (cur.val < key) {
                    cur = cur.right;
                    isLeft = false;
                } else {
                    cur = cur.left;
                    isLeft = true;
                }
            }
            // 若没找到要删除的节点
            if (cur == null) {
                return root;
            }

            // 处理删除节点的情况
            TreeNode replacement = getReplacement(cur);
            if (pre == null) {
                // 要删除的是根节点
                return replacement;
            } else {
                // 要删除的不是根节点
                if (isLeft) {
                    pre.left = replacement;
                } else {
                    pre.right = replacement;
                }
                return root;
            }
        }

        private static TreeNode getReplacement(TreeNode node) {
            if (node.left == null && node.right == null) {
                // 叶子节点
                return null;
            } else if (node.left == null || node.right == null) {
                // 只有一个子节点
                return node.left == null ? node.right : node.left;
            } else {
                // 有两个子节点
                TreeNode successor = findSuccessor(node.right);
                successor.left = node.left;
                return node.right;
            }
        }

        private static TreeNode findSuccessor(TreeNode node) {
            while (node.left != null) {
                node = node.left;
            }
            return node;
        }
    }
}
