class BT{
    int root;
    Node left;
    Node right;

    public BT(int key){
        root = key;
        left = null;
        right = null;
    }
}
public class BinaryTreePath_DFS {
    static Node root;

    public BinaryTreePath_DFS() {
        root = null;
    }

    public static boolean haspath(Node root, int sum){
        if(root == null)
            return false;

        if(root.data == sum && root.left == null && root.right == null)
            return true;

        return haspath(root.left,sum- root.data) || haspath(root.right,sum-root.data);
    }

    public static void main(String[] args) {
        root = new Node(12);
        root.left = new Node(7);
        root.right = new Node(1);
        root.left.left = new Node(9);
        root.left.left.left = new Node(3);
        root.right.left = new Node(10);
        root.right.right = new Node(5);

        int sum = 23;
        boolean ans = haspath(root,sum);
        System.out.print("The Binary Tree Path of DFS is exist : "+ ans);
    }

}
