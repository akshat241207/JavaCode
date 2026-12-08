class MT{
    int data;
    Node left;
    Node right;

    public MT(int key){
        data = key;
        left = null;
        right = null;
    }
}
public class MergeTwoTree {
    static Node root1,root2;

    public MergeTwoTree() {
        root1 = null;
        root2 = null;
    }

    public static void Traverse(Node root){
        if(root == null) return;
        System.out.println(root.data + " ");
        Traverse(root.left);
        Traverse(root.right);
    }

    public static Node Merge(Node root1, Node root2){
        if(root1 == null) return root2;
        if(root2 == null) return root1;

        root1.data += root2.data;

        root1.left = Merge(root1.left, root2.left);
        root1.right = Merge(root1.right, root2.right);

        return root1;

    }

    public static void main(String[] args) {
        root1 = new Node(1);
        root1.left = new Node(2);
        root1.right = new Node(3);
        root1.right.left = new Node(4);
        root1.right.right = new Node(5);

        root2 = new Node(2);
        root2.left = new Node(4);
        root2.right = new Node(5);
        root2.left.left = new Node(3);
        root2.left.right = new Node(1);
        root2.right.left = new Node(6);

        Node root = Merge(root1, root2);
        Traverse(root);

    }
}
