public class maxSumAvg {
    public static double maxAvgSum(int[] arr, int k){
        double windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        double maxSum = windowSum;

        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i] - arr[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }



        return (double)maxSum/k;

    }


    public static void main(String[] args) {
        int[] arr = {1,12,-5,-6,50,3};
        int k = 4;
        double ans = maxAvgSum(arr,k);
        System.out.println("The Average Subarray sum is : " +ans);
    }
}
