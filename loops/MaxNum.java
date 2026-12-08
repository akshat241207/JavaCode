public class MaxNum {
    public static void main(String[] args) {
        int arr[]  = ArrayUtility.inputarray();


        int max = Integer.MIN_VALUE;
        for (int num : arr){
            if(num > max){
                max = num;
            }
        }
        System.out.println("Maximun number of the array is : "+ max);
    }
}
