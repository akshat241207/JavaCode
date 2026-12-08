import java.util.Queue;
import java.util.LinkedList;

class C{
    int data;
    Node left;
    Node right;

    public C(int key){
        data = key;
        left = null;
        right = null;
    }
}
public class Minimum_depthBFS {
    static Node root;

    public Minimum_depthBFS() {
        root= null;
    }

    public static int MinDepth(Node root){
        if(root == null){
            return 0;
        }

        Queue <Node> queue = new LinkedList<>();
        queue.offer(root);

        int minimun_depth = 0;

        while(!queue.isEmpty()){
            minimun_depth += 1;
            int levelsize = queue.size();

            for (int i = 0; i < levelsize; i++){
                Node current = queue.poll();

                if(current.left == null && current.right == null){
                    return minimun_depth;
                }

                if(current.left != null) queue.offer(current.left);
                if(current.right != null) queue.offer(current.right);
            }
        }
        return minimun_depth;
    }

    public static void main(String[] args) {
        root = new Node(1);
        root.left = new Node(4);
        root.right = new Node(3);
        root.left.left = new Node(6);
        root.left.right = new Node(8);
        root.left.right.left = new Node(5);
        root.left.right.right = new Node(9);
        root.right.right = new Node(7);

        int ans = MinDepth(root);
        System.out.print("The Minimum Depth of thw BFS is : "+ans);

    }
}
