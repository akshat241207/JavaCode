class Sum{
    int data;
    Node left;
    Node right;

    public Sum(int key){
        data = key;
        left = null;
        right = null;
    }

}
public class SumRootToLeafNumber_DFS {
    static Node root;

    public SumRootToLeafNumber_DFS() {
        root = null;
    }

    public static int RootToLeaf(Node root){
        return sum(root, 0);
    }

    public static int sum(Node root, int psum){
        if(root==null) return 0;

        psum = psum * 10 + root.data;
        if(root.left == null && root.right == null) return psum;
        return sum(root.left,psum) + sum(root.right, psum);
    }

    public static void main(String[] args) {
        root = new Node(3);
        root.left = new Node(7);
        root.right = new Node(1);
        root.left.left = new Node(9);
        root.right.left = new Node(4);
        root.right.right = new Node(5);


        int ans = RootToLeaf(root);
        System.out.println("The Sum of Root to Leaf Number is : "+ ans);
    }
}
