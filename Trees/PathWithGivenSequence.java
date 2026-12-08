class P{
    int data;
    Node left;
    Node right;

    public P(int key){
        data = key;
        left = null;
        right = null;
    }
}
public class PathWithGivenSequence {
    static Node root;

    public PathWithGivenSequence() {
        root = null;
    }

    public static boolean path(Node root, int[] arr, int index){
        if(root == null) return false;

        if(root.data != arr[index] || index >= arr.length){
            return false;
        }
        if(root.left == null && root.right == null && root.data == arr[index]){
            return true;
        }
        return path(root.left,arr,index + 1) || path(root.right,arr,index + 1);
    }

    public static boolean finalpath(Node root, int[] arr){
        if(root == null) return arr.length == 0;

        return path(root,arr,0);
    }

    public static void main(String[] args) {
        root = new Node(3);
        root.left = new Node(7);
        root.right = new Node(1);
        root.left.left = new Node(9);
        root.right.left = new Node(2);
        root.right.right = new Node(5);
        root.right.left.right = new Node(6);

        int[] arr = {3,1,2};
        boolean ans = finalpath(root,arr);

        System.out.println("The Path with Given Sequence is : "+ ans);
    }
}
