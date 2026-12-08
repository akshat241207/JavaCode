import java.util.Queue;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedList;
class LeftView{
    int data;
    Node left;
    Node right;

    public LeftView(int key){
        data = key;
        left = null;
        right = null;
    }
}
public class LeftView_BFS {
    static  Node root;

    public LeftView_BFS() {
        root = null;
    }


    public static List<Integer> leftview(Node root){
        List<Integer> result = new ArrayList<>();

        if(root == null) return result;

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int levelsize = queue.size();

            for (int i = 0; i < levelsize; i++){
                Node current = queue.poll();

                if (i == 0){
                    result.add(current.data);
                }

                if(current.left != null) queue.offer(current.left);
                if(current.right != null) queue.offer(current.right);
            }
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


        System.out.print("The Left View of this tree is : "+ leftview(root));
    }
}
