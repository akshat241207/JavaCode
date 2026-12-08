import java.util. List;
import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;

class A{
    int data;
    Node left;
    Node right;

    public A(int key){
        data = key;
        left = null;
        right = null;
    }
}
public class Zigzag_Traversal {
    static Node root;

    Zigzag_Traversal() {
        root = null;
    }
    public static List<List<Integer>> Traverse(Node root){
        List<List<Integer>> ZigZag = new ArrayList<>();
        Boolean LefttoRight = true;

        if(root == null) return ZigZag;

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while(!queue.isEmpty()){
            int levelSize = queue.size();

            List<Integer> Currentlevel = new ArrayList<>();

            for (int i = 0; i < levelSize; i++){
                Node Current = queue.poll();
                if(LefttoRight)
                    Currentlevel.add(Current.data);
                else
                    Currentlevel.add(0,Current.data);


                if(Current.left != null){
                    queue.offer(Current.left);
                }
                if(Current.right != null){
                    queue.offer(Current.right);
                }
            }
            ZigZag.add(Currentlevel);
            LefttoRight = !LefttoRight;
        }
        return ZigZag;
    }
    public static void main(String[] args) {
        Zigzag_Traversal abc = new Zigzag_Traversal();
        abc.root = new Node(12);
        abc.root.left = new Node(7);
        abc.root.right = new Node(1);
        abc.root.left.right = new Node(9);
        abc.root.right.left = new Node(10);
        abc.root.right.right = new Node(5);

        System.out.println("The ZigZag Traversal is : ");
        List<List<Integer>> result = Traverse(abc.root);

        for (List<Integer> ans : result){
            System.out.println(ans);
        }
    }
}
