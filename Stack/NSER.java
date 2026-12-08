import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;
import java.util.List;
public class NSER {
    public static ArrayList<Integer> nextSmallerElementToRight(int [] arr, int n){
        ArrayList<Integer> l = new ArrayList<>();
        Stack<Integer> s = new Stack<>();

        for(int i = n - 1; i >= 0; i--){
            while(!s.empty() && s.peek() >= arr[i]){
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
        Collections.reverse(l);
        return l;
    }

    public static void main(String[] args) {
        int arr[] = {2,4,6,1,3,9,7};
        int n = arr.length;
        ArrayList<Integer> ans = nextSmallerElementToRight(arr,n);
        System.out.println(ans);
    }
}
