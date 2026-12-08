import java.util.ArrayList;
import java.util.Stack;

public class NSEL {
    public static ArrayList<Integer> nextSmallerElementToLeft(int []arr, int n){
        ArrayList<Integer> l = new ArrayList<>();
        Stack<Integer> s = new Stack<>();

        for (int i = 0; i < arr.length; i++){
            while (!s.empty() && s.peek() >= arr[i]){
                s.pop();
            }

            if(s.empty()){
                l.add(-1);
            }
            else{
                l.add(s.peek());
            }

            s.push(arr[i]);
        }
        return l;
    }

    public static void main(String[] args) {
        int arr[] = {4,1,5,9,2};
        int n = arr.length;
        ArrayList<Integer> ans = nextSmallerElementToLeft(arr,n);
        System.out.println(ans);
    }
}
