import java.util.LinkedList;
import java.util.Queue;

class B{
    int data;
    Node left;
    Node right;

    public B(int key){
        data = key;
        left = null;
        right = null;
    }
}
public class LevelMaximum {
    static Node root;

    public LevelMaximum() {
        root = null;
    }

    public static int levelmax(Node root) {
        if(root == null){
            return 0;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        int MaximumSum = Integer.MIN_VALUE;
        int level = 0;
        int currentLevel = 0;

        while(!queue.isEmpty()){
            int sum = 0;
            int levelsize = queue.size();
            currentLevel++;

            for (int i = 0; i < levelsize; i++){
                Node current = queue.poll();
                sum = sum + (current.data);


                if(current.left != null) queue.offer(current.left);
                if(current.right != null) queue.offer(current.right);
            }
            if(sum > MaximumSum){
                MaximumSum = sum;
                level = currentLevel;
            }
        }
        return level;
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

        int ans = levelmax(root);
        System.out.println("The Maximum Level Sum is : "+ans);
    }
}
