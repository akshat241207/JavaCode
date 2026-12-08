public class StackCreation {
    static final int MAX = 1000;

    int top;
    int arr[] = new int[MAX];

    StackCreation() {
        top = -1;
    }

    boolean isEmpty(){
        if(top < 0) return true;
        else return false;
    }

    boolean isFull(){
        if(top >= MAX - 1) return true;
        else return false;
    }

    boolean Push(int value){
        if(isFull()){
            System.out.println("Stack Overflow");
            return false;
        }
        else{
            top++;
            arr[top] = value;
            System.out.println("The element is pushed and the top points to : " +arr[top]);
            return true;
        }
    }

    int Pop(){
        if(isEmpty()){
            System.out.println("Stack Underflow");
            return -1;
        }
        else{
            int deletedElement = arr[top];
            top--;
            return deletedElement;
        }
    }


    int peek(){
        if(isEmpty()){
            System.out.println("There is no record in the stack");
            return -1;
        }

        int peekElement = arr[top];
        return peekElement;
    }

    public static void main(String[] args) {
        StackCreation stack = new StackCreation();
        stack.Push(10);
        stack.Push(20);
        stack.Push(30);

        int temp = stack.Pop();
        int temp1 = stack.Pop();

        System.out.println("Deleted element is : "+temp);
        System.out.println("Deleted element is : "+temp1);
        System.out.println("Top element is : "+stack.peek());
    }
}
