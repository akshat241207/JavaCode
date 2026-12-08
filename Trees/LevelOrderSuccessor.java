import java.util.LinkedList;
import java.util.Queue;

class N{
    int data;
    Node left;
    Node right;

    public N(int key){
        data = key;
        left = null;
        right = null;
    }
}
public class LevelOrderSuccessor {
    static Node root;

    public LevelOrderSuccessor() {
        root = null;
    }

    public static Node Travseral(Node root,int key) {
        if (root == null) return null;

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            if (current.left != null)
                queue.offer(current.left);

            if (current.right != null)
                queue.offer(current.right);

            if (current.data == key) {
                break;
            }
        }
        return queue.poll();
    }

    public static void main(String[] args) {
        root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        int key = 4;
        Node ans = Travseral(root,key);
        System.out.print("The Level Order Successor of the given Key is : "+ans.data);
    }
}
