public class floor {
    public static int floor(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;

        if(target > arr[arr.length-1]){
            return -1;
        }

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(arr[mid] >= target){
                end = mid - 1;
            }
            else{
                start = mid + 1;
            }
        }
        return arr[end];
    }


    public static void main(String[] args) {
        int[] arr = {2,3,5,9,14,16,18};
        int target = 5;

        int ans = floor(arr,target);
        System.out.println("Floor of "+target+" is : "+ans);
    }
}
