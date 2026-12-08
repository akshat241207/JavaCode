class LCA{
    int data;
    Node left;
    Node right;

    public LCA(int key){
        data = key;
        left = null;
        right = null;
    }
}
public class LowestCommonAncestor {
    static Node root;

    public LowestCommonAncestor() {
        root = null;
    }

    public static Node LowestAncestor(Node root, Node p, Node q){
        if(root == null) return null;

        if(root.data == p.data || root.data == q.data) {
            return root;
        }

        Node left = LowestAncestor(root.left,p,q);
        Node right = LowestAncestor(root.right,p,q);

        if(left != null && right != null){
            return root;
        }
        return left != null?left:right;
    }

    public static void main(String[] args) {
        root = new Node(3);
        root.left = new Node(5);
        root.right = new Node(1);
        root.left.left = new Node(6);
        root.left.right = new Node(2);
        root.left.right.left = new Node(7);
        root.left.right.right = new Node(4);
        root.right.left = new Node(0);
        root.right.right = new Node(8);

        Node p = root.left.right.left;
        Node q = root.left.right.right;
        Node ans = LowestAncestor(root,p,q);
        System.out.println("The Lowest Common Ancestor of the Binary Tree is : "+ans.data);
    }
}
