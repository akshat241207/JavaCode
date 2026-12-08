import java.util.ArrayList;
import java.util.List;
public class SetMismatch {
    public List<Integer> findErrorNums(int[] arr) {
        int i = 0;
        while(i < arr.length){
            int correct = arr[i] - 1;
            if(arr[i] != arr[correct]){
                swap(arr,i,correct);
            }
            else{
                i++;
            }
        }

        List<Integer> ans = new ArrayList<>();
        for (int index = 0; index < arr.length; index++){
            if(arr[index] != index + 1){
                ans.add(arr[index]);
                ans.add(index + 1);
            }
        }
        return ans;
    }

    public static void swap(int[] arr, int first, int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
    public static void main(String[] args) {
        int[] arr = {2,1,4,2,6,5};
        SetMismatch obj = new SetMismatch();
        List<Integer> ans = obj.findErrorNums(arr);
        System.out.println(ans);
    }
}
