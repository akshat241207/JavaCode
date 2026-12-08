public class SplitArray {
    public static int splitArraySum(int[] arr ,int k){
        int start = 0;
        int end = 0;
        for (int i = 0; i < arr.length; i++){
            start = Math.max(start,arr[i]);
            end = end + arr[i];
        }

    // apply binary search
        while(start < end){
            //try for middle as potential ans
            int mid = start + (end - start) / 2;

            int sum = 0;
            int peices = 1;
            for(int num : arr){
                if(sum + num <= mid){
                    sum = sum + num;
                }
                else{
                    sum = num;
                    peices++;
                }
            }

            if(peices <= k){
                end = mid;
            }
            else if(peices > k){
                start = mid + 1;
            }
        }
        return end;
    }


    public static void main(String[] args) {
        int[] arr = {7,2,5,8,10};
        int k = 2;
        int ans = splitArraySum(arr,k);
        System.out.println("the largest sum is : " + ans);
    }
}
