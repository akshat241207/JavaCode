public class num_occurrences {
    public static void main(String[] args) {
        int[] arr = ArrayUtility.inputArray();
        int target = 1;
        int ans = occur(arr,target);
        System.out.print("the target is occur in th array is : "+ans);
    }

    public static int occur(int arr[],int target){
        int count = 0;
        for (int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                count++;
            }
        }
        return count;
    }
}



