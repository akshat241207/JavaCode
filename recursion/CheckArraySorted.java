public class CheckArraySorted {
    public static boolean check(int[] arr, int i){
        if(i == arr.length - 1){
            return true;
        }
        return arr[i] < arr[i + 1] && check(arr, i + 1);
    }
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,8,12};
        int i = 0;
        if(check(arr, i)){
            System.out.println("The array is sorted ");
        }
        else{
            System.out.println("The array is not sorted ");
        }
    }
}
