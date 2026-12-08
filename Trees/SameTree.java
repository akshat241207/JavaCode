//import java.util.ArrayList;
//import java.util.LinkedList;
//import java.util.List;
//import java.util.Queue;
//
//class ST{
//    int data;
//    Node left;
//    Node right;
//
//    public ST(int key){
//        data = key;
//        left = null;
//        right = null;
//    }
//}
//public class SameTree {
//    static ST root1;
//    static ST root2;
////
////    public SameTree() {
////        root1 = null;
////        root2 = null;
////    }
//
//    public static boolean sameTree(ST root1 , ST root2){
//        if(root1 == null) return false;
//        if(root2 == null) return false;
//
//        Queue<ST> queue1 = new LinkedList<>();
//        queue1.offer(root1);
//        Queue<ST> queue2 = new LinkedList<>();
//        queue2.offer(root2);
//
//        List<Integer> list1 = new ArrayList<>();
//        List<Integer> list2 = new ArrayList<>();
//
//        while (!queue1.isEmpty() && !queue2.isEmpty()){
//            ST node1 = queue1.poll();
//            ST node2 = queue2.poll();
//
//            list1.add(node1.data);
//            list2.add(node2.data);
//
//            if(node1.left != null) queue1.offer(node1.left);
//            if(node2.left != null) queue2.offer(node2.left);
//
//            if (node1.right != null) queue1.offer(node1.right);
//            if (node2.right != null) queue2.offer(node2.right);
//
//            if(list1 == list2) {
//                return true;
//            }
//        }
//        return false;
//    }
//
//    public static void main(String[] args) {
//        root1 = new ST(1);
//        root1.left = new ST(2);
//        root1.right = new ST(3);
//
//        root2 = new ST(1);
//        root2.left = new ST(2);
//        root2.right = new ST(3);
//
//        sameTree(root1,root2);
//    }
//}
//
//


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class ST {
    int data;
    ST left;
    ST right;

    public ST(int key) {
        data = key;
        left = null;
        right = null;
    }
}

public class SameTree {
    static ST root1;
    static ST root2;

    public static boolean sameTree(ST p, ST q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;

        Queue<ST> queue1 = new LinkedList<>();
        Queue<ST> queue2 = new LinkedList<>();

        queue1.offer(p);
        queue2.offer(q);

        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();

        while (!queue1.isEmpty() && !queue2.isEmpty()) {
            ST node1 = queue1.poll();
            ST node2 = queue2.poll();

            list1.add(node1.data);
            list2.add(node2.data);

            if (node1.left != null) queue1.offer(node1.left);
            if (node2.left != null) queue2.offer(node2.left);

            if (node1.right != null) queue1.offer(node1.right);
            if (node2.right != null) queue2.offer(node2.right);
        }
        if(list1 == list1)
            return true;
        return false;

    }

    public static void main(String[] args) {
        root1 = new ST(1);
        root1.left = new ST(2);
        root1.right = new ST(3);

        root2 = new ST(1);
        root2.left = new ST(2);
        root2.right = new ST(3);

        sameTree(root1, root2);

    }
}
