import java.util.Arrays;
public class FirstMissing {
    public static int firstMissingPositive(int[] arr) {
        Arrays.sort(arr);
        int index = 1;  // start with 1, the first positive
        while(true){
            int ans = search(arr, index);
            if(ans == -1){        // not found
                return index;
            }
            index++;
        }
    }


    public static int search(int [] arr, int target){
        int start = 0;
        int end = arr.length - 1;

        while(start <= end){
            int mid = (start + end)/2;
            if(arr[mid] > target) end = mid - 1;
            else if(arr[mid] < target) start = mid + 1;
            else return mid;
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {7,8,9,11,12};
        int ans = firstMissingPositive(arr);
        System.out.println(ans);
    }
}
