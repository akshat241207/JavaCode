import java.util.LinkedList;
import java.util.Queue;

class M{
    int data;
    Node left;
    Node right;

    public M(int key){
        data = key;
        left = null;
        right = null;
    }
}
public class Maximum_depthBFS {
    static Node root;

    public Maximum_depthBFS() {
        root = null;
    }

    public static int MaxDepth(Node root){
        if(root == null){
            return 0;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        int Maximun_Depth = 0;

        while(!queue.isEmpty()){
            int levelsize = queue.size();
            Maximun_Depth += 1;

            for (int i = 0; i < levelsize; i++){
                Node current = queue.poll();

                if(current.left != null) queue.offer(current.left);
                if(current.right != null) queue.offer(current.right);

            }
        }
        return Maximun_Depth;

    }

    public static void main(String[] args) {
        root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.right.left = new Node(5);
        root.right.right = new Node(6);
        root.right.left.left = new Node(7);
        root.right.right.left = new Node(8);
        root.right.left.left.left = new Node(9);
        root.right.left.left.right = new Node(10);
        root.right.left.left.left.right = new Node(11);

        int ans = MaxDepth(root);
        System.out.print("The Maxmimum Depth of thw BFS is : "+ans);
    }
}
