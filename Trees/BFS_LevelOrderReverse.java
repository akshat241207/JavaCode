import java.util.*;
import java.util.Collection;
class Rev{
    int data;
    Node left;
    Node right;

    public Rev(int key){
        data = key;
        left = null;
        right = null;
    }
}
public class BFS_LevelOrderReverse {
    static Node root;

    public BFS_LevelOrderReverse() {
        root = null;
    }


    public static List<List<Integer>> RevTraversal(Node root){
        List<List<Integer>> result = new ArrayList<>();

        if(root == null) return result;

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while(!queue.isEmpty()){
            int levelsize = queue.size();

            List<Integer> currentLevel = new ArrayList<>();

            for(int i = 0; i < levelsize; i++){
                Node current = queue.poll();
                currentLevel.add(current.data);

                if(current.left != null)
                    queue.offer(current.left);
                if(current.right != null)
                    queue.offer(current.right);
            }
            result.add(currentLevel);
        }
        return result;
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

        System.out.println("The BFS (Level Order) traversal of the tree is:");
        List<List<Integer>> result = RevTraversal(root);
        Collections.reverse(result);
        for (List<Integer> ans : result){
            System.out.println(ans);
        }
    }
}
