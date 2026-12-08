import java.util.ArrayList;
import java.util.List;

public class returnArrayList {

    private static ArrayList<Integer> search(int[] arr, int target, int i, ArrayList<Integer> list){

        if(i == arr.length){
            return list;
        }
        if(arr[i] == target){
            list.add(i);
        }
        return search(arr, target, i+1, list);
    }
    public static void main(String[] args) {
        int[] arr = {2,3,1,4,4,5};
        int target = 4;
        int i = 0;
        System.out.println(search(arr, target, i, new ArrayList<>()));
    }
}
