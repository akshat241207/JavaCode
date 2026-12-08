import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

class abc{
    int data;
    Node left;
    Node right;

    public abc(int key){
        data = key;
        left = null;
        right = null;
    }
}
    public class BFS_LevelOrder {
    static Node root;

    BFS_LevelOrder(){
        root = null;
    }

    public static List<List<Integer>> traverse(Node root){
        List<List<Integer>> bfs = new ArrayList<>();

        if(root == null) return bfs;

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();
            for (int i = 0; i < levelSize; i++){
                Node current = queue.poll();
                currentLevel.add(current.data);

                if(current.left != null){
                    queue.offer(current.left);
                }
                if(current.right != null){
                    queue.offer(current.right);
                }
            }
            bfs.add(currentLevel);
        }
        return bfs;
    }


        public static void main(String[] args) {
            BFS_LevelOrder tree = new BFS_LevelOrder();
            tree.root = new Node(1);
            tree.root.left = new Node(2);
            tree.root.right = new Node(3);
            tree.root.left.left = new Node(4);
            tree.root.left.right = new Node(5);
            tree.root.right.left = new Node(6);
            tree.root.right.right = new Node(7);

            System.out.println("The BFS (Level Order) traversal of the tree is:");
            List<List<Integer>> result = traverse(tree.root);

            for (List<Integer> ans : result){
                System.out.println(ans);
            }

        }
}

