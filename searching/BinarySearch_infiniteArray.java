public class BinarySearch_infiniteArray {
    public static int BinarySearch(int[] arr, int target, int start, int end){
        while(start <= end){
            int mid = start + (end - start) / 2;

            if(arr[mid] < target){
                start = mid + 1;
            }
            else if(arr[mid] > target){
                end = mid - 1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }

    static int findingRange(int[] arr, int target){
    // first find the range
    // first start with a box of size 2
        int start = 0;
        int end = 1;

    //condition for the target that lie in the range
        while(target > arr[end]){
            int newStart = end + 1;
            //double the box value
            //end = previous end + sizeofbox * 2
            end = end + (end-start+1) * 2;
            start = newStart;

        }

        return BinarySearch(arr,target,start,end);
    }


    public static void main(String[] args) {
        int[] arr = {3,5,7,9,10,90,100,130,140,160,170};
        int target = 10;
        int ans = findingRange(arr,target);
        System.out.println("the element is found : "+ans);
    }
}
