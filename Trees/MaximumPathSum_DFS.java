class MP{
    int data;
    Node left;
    Node right;

    public MP(int key){
        data = key;
        left = null;
        right = null;
    }
}
public class MaximumPathSum_DFS {
    static Node root;

    public MaximumPathSum_DFS() {
        root = null;
    }
    static int maxsum = Integer.MIN_VALUE;
    public static int MaximumPathSum(Node root){
        maxsum = Integer.MIN_VALUE;
        MaxSum(root);
        return maxsum;
    }

    public static int MaxSum(Node root){
        if(root == null){
            return 0;
        }

        int leftsum = MaxSum(root.left);
        int rightsum = MaxSum(root.right);

        leftsum = Math.max(leftsum,0);
        rightsum = Math.max(rightsum,0);

        int CurrentSum = leftsum+rightsum+root.data;
        maxsum = Math.max(maxsum,CurrentSum);
        return root.data + Math.max(leftsum, rightsum);
    }

    public static void main(String[] args) {
        root = new Node(-10);
        root.left = new Node(9);
        root.right = new Node(20);
        root.right.left = new Node(15);
        root.right.right = new Node(7);

        int ans = MaximumPathSum(root);
        System.out.println("The Maximum path Sum of Binary Tree is : "+ans);
    }
}
