public class searchInmountain {
    public static int peak(int[] arr){
        int start = 0;
        int end = arr.length-1;

        while(start < end){
            int mid = (start + end)/2;
            if(arr[mid] > arr[mid+1]){
                end = mid;
            }
            else if(arr[mid] < arr[mid+1]){
                start = mid + 1;
            }
        }
        return start;
    }

//    int search(int[] arr,int target){
//        int peak = peak(arr);
//        int firstTry = orderAgnosticBS(arr,target,0,peak);
//        if(firstTry != -1){
//            return firstTry;
//        }
//        return orderAgnosticBS(arr,target,peak+1,arr.length-1);
//    }
    public static void main(String[] args) {

    }
}
