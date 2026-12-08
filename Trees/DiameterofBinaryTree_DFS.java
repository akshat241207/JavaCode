import java.util.Currency;

class DB{
    int data;
    Node left;
    Node right;

    public DB(int key){
        data = key;
        left = null;
        right = null;
    }
}

public class DiameterofBinaryTree_DFS {

    static Node root;

    public DiameterofBinaryTree_DFS() {
        root = null;
    }

    static int diameter = 0;
    public static int height(Node root){
        if(root == null) return 0;
        int left = height(root.left);
        int right = height(root.right);

        int CurrentDiameter = left + right;
        diameter = Math.max(CurrentDiameter,diameter);
        return Math.max(left,right) + 1;
    }

    public static int DiameterOfBinaryTree(Node root){
        height(root);
        return diameter;
    }

    public static void main(String[] args) {
        root = new Node(3);
        root.left = new Node(4);
        root.right = new Node(5);
        root.left.left = new Node(6);
        root .right.left = new Node(7);
        root.right.right = new Node(8);
        root.right.right.right = new Node(2);


        int ans = DiameterOfBinaryTree(root);
        System.out.println("The diameter of the Binary tree is : "+ ans);

    }
}
