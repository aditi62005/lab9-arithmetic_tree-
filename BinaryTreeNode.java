// BinaryTreeNode.java
public class BinaryTreeNode {
    String val;
    BinaryTreeNode parent;
    BinaryTreeNode left;
    BinaryTreeNode right;

    public BinaryTreeNode(String val) {
        this.val = val;
        this.parent = null;
        this.left = null;
        this.right = null;
    }

    public void preorder() {
        System.out.print(val + " ");
        if (left != null) left.preorder();
        if (right != null) right.preorder();
    }

    public void inorder() {
        boolean wrap = left != null || right != null;
        if (wrap) System.out.print("( ");
        if (left != null) left.inorder();
        System.out.print(val + " ");
        if (right != null) right.inorder();
        if (wrap) System.out.print(") ");
    }

    public void postorder() {
        if (left != null) left.postorder();
        if (right != null) right.postorder();
        System.out.print(val + " ");
    }
}
