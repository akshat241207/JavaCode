import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class BL{
    int data;
    Node left;
    Node right;

    public BL(int key){
        data = key;
        left = null;
        right = null;
    }
}
public class BottomLeft {
    static Node root;

    public BottomLeft() {
        root = null;
    }

    public static int BottomLeft(Node root){
        ArrayList<Integer> numbers = new ArrayList<>();

        if (root == null) return 0;

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        int lastNumber = 0;
        while(!queue.isEmpty()){
            int levelsize = queue.size();

            for (int i = 0; i < levelsize; i++){
                Node current = queue.poll();

                if (i == 0){
                    numbers.add(current.data);
                }

                if(current.left != null) queue.offer(current.left);
                if(current.right != null) queue.offer(current.right);
            }
            lastNumber = numbers.get(numbers.size() - 1);
        }
        return lastNumber;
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

        int ans = BottomLeft(root);
        System.out.println("The Bottom Left Value is : "+ans);
    }
}
