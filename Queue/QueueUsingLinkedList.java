class Node{
    int data;
    Node next;

    public Node(int key){
        data = key;
        next = null;
    }
}
public class QueueUsingLinkedList {
    static Node front;
    static Node rear;

    QueueUsingLinkedList(){
        front = null;
        rear = null;
    }

    public void enqueue(int item){
        Node new_node = new Node(item);
        new_node.data = item;

        if(rear == null){
            front = new_node;
            rear = new_node;
            System.out.println("Enqueue operation is done, rear at : "+ rear.data);
            return;
        }

        rear.next = new_node;
        rear = new_node;
        System.out.println("Enqueue operation is done, rear at : "+ rear.data);
    }

    public int dequeue(){
        if(front == null){
            return -1;
        }

        Node temp = front;
        front = front.next;

        if(front == null)
            rear = null;

        return temp.data;
    }

    int peek(){
        if(front == null) return -1;
        return front.data;
    }

    public static void main(String[] args) {
        QueueUsingLinkedList q = new QueueUsingLinkedList();
        q.enqueue(11);
        q.enqueue(12);
        q.enqueue(13);
        q.enqueue(14);

        int del = q.dequeue();
        System.out.println("Deleted Element is : "+del);
        del = q.dequeue();
        System.out.println("Deleted Element is : "+del);
        del = q.dequeue();
        System.out.println("Deleted Element is : "+del);
        System.out.println("Front Element is : "+q.peek());
    }
}
