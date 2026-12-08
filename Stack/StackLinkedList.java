class Node{
    int data;
    Node next;

    public Node(int key){
        data = key;
        next = null;
    }
}
public class StackLinkedList {

    static Node root;

    public StackLinkedList() {
        root = null;
    }

    boolean isEmpty(){
        if(root == null){
            return true;
        }
        return false;
    }

    void push(int key){
        Node node = new Node(key);
        node.next = root;
        root = node;

        System.out.println("The element is pushed and top point to : "+ root.data);
    }

    int pop(){
        int deletedElement = -1;
        if(isEmpty()){
            System.out.println("Stack Underflow");
        }
        else{
            deletedElement = root.data;
            root = root.next;
        }
        return deletedElement;
    }

    int peek(){
        int TopElement = -1;
        if(isEmpty()){
            System.out.println("No element in stack");
        }
        else{
            TopElement = root.data;
        }
        return TopElement;
    }


    public static void main(String[] args) {
        StackLinkedList st = new StackLinkedList();
        st.push(20);
        st.push(30);
        st.push(40);

        int temp = st.pop();
        int top = st.peek();

        System.out.println("Deleted element is : "+temp);
        System.out.println("Top element is : "+top);
    }
}
