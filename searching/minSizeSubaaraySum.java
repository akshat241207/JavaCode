public class minSizeSubaaraySum {
    public static int minSubArraylen(int[] arr, int target){
        int windowSum = 0;
        int len = Integer.MAX_VALUE;
        int left = 0;
        for (int i = 0; i < arr.length; i++){
            windowSum += arr[i];

            while(windowSum >= target)
            {
                if(windowSum >= target){
                    len = Math.min(len,i - left + 1);
                    windowSum -= arr[left];
                    left++;
                }
            }
        }
        return len;
    }



    public static void main(String[] args) {
        int[] arr = {2,3,1,2,4,3};
        int target = 7;
        int ans = minSubArraylen(arr,target);
        System.out.println("The minimum Subarray Sum is : "+ ans);
    }
}
