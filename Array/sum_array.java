public class sum_array {
    public static void main(String[] args) {
        int[]  numArr = ArrayUtility.inputArray();
        long sum = sum(numArr);
        long avg = average(numArr);
        System.out.print("the sum of the numbers is : "+ sum);
        System.out.println();
        System.out.print("the average of the numbers is : "+avg);
    }

    public static long sum(int[] numArray){
        int sum = 0;
        for(int i = 0; i < numArray.length; i++){
            sum = sum + numArray[i];
        }
        return sum;
    }

    public static long average(int[] numArray){
        long arr = sum(numArray) / numArray.length;

        return arr;
    }
}
