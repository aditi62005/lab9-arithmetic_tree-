// ExpressionTreeDriver.java
public class ExpressionTreeDriver {
    public static void main(String[] args) {
        BinaryTreeNode root = new BinaryTreeNode("*");
        BinaryTreeNode a = new BinaryTreeNode("+");
        BinaryTreeNode b = new BinaryTreeNode("-");
        root.left = a; a.parent = root;
        root.right = b; b.parent = root;

        BinaryTreeNode n3 = new BinaryTreeNode("3");
        BinaryTreeNode n7 = new BinaryTreeNode("7");
        BinaryTreeNode n9 = new BinaryTreeNode("9");
        BinaryTreeNode n4 = new BinaryTreeNode("4");

        a.left = n3; n3.parent = a;
        a.right = n7; n7.parent = a;
        b.left = n9; n9.parent = b;
        b.right = n4; n4.parent = b;

        System.out.println("Preorder");
        root.preorder();
        System.out.println();

        System.out.println("Inorder");
        root.inorder();
        System.out.println();

        System.out.println("Postorder");
        root.postorder();
        System.out.println();
    }
}
