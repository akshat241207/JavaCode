public class QueueUsingArray {
    int SIZE = 10;
    int front;
    int rear;
    int queue[] = new int[SIZE];

    QueueUsingArray(){
        front = -1;
        rear = -1;
    }

    boolean isFull(){
        if(front == 0 && rear == SIZE - 1){
            return true;
        }
        if(rear + 1 == front){
            return true;
        }
        return false;
    }

    boolean isEmpty(){
        if(front == -1){
            return true;
        }
        else{
            return false;
        }
    }

    void enQueue(int element){
        if(isFull()){
            System.out.println("Queue is Full");
        }
        else{
            if(front == -1){
                front = 0;
            }
            rear = (rear+1) % SIZE;
            queue[rear] = element;
            System.out.println("Enqueue operation done, rear at: " + element);
        }
    }

    int deQueue(){
        int element;
        if(isEmpty()){
            System.out.println("Queue is Empty");
            return -1;
        }
        else{
            element = queue[front];
            if(rear == front){
                front = -1;
                rear = -1;
            }
            else{
                front = (front+1)%SIZE;
            }
            return element;
        }
    }

    public static void main(String[] args) {
        QueueUsingArray q = new QueueUsingArray();
        q.enQueue(11);
        q.enQueue(12);
        q.enQueue(13);
        q.enQueue(14);
        int deleted = q.deQueue();
        System.out.println("Deleted element is: "+ deleted);
    }
}
