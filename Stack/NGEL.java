import java.util.ArrayList;
import java.util.Stack;
public class NGEL {
    public ArrayList<Integer> nextGreaterElementToLeft(int arr[], int n){
        ArrayList<Integer> v = new ArrayList<>();
        Stack<Integer> s = new Stack<>();

        for(int i = 0; i < arr.length; i++){
            while(!s.empty() && s.peek() <= arr[i]){
                s.pop();
            }

            if(s.empty()){
                v.add(-1);
            }
            else{
                v.add(s.peek());
            }

            s.push(arr[i]);
        }
        return v;
    }

    public static void main(String[] args) {
        NGEL ng = new NGEL();
        int arr[] = {4,3,9,5,6,2,7};
        int n = arr.length;

        ArrayList<Integer> ans = ng.nextGreaterElementToLeft(arr,n);
        System.out.println(ans.toString());

    }
}
