public class check_arraySort {
    public static void main(String[] args) {
        int [] arr = ArrayUtility.inputArray();
        boolean isInc = isDecreasing(arr);
        boolean isDec = isDecreasing(arr);

        if(isInc || isDec){
            System.out.print("Your array is sorted");
        }
        else{
            System.out.print("your array is not sorted");
        }
    }

    public static boolean isIncrreasing(int[] numArr){
        int i = 1;
        while(i < numArr.length){
            if(numArr[i] < numArr[i-1]){
                return false;
            }
            i++;
        }
        return true;
    }

    public static boolean isDecreasing(int[] numArr){
        int i = 1;
        while(i < numArr.length){
            if(numArr[i] < numArr[i-1]){
                return false;
            }
            i++;
        }
        return true;
    }
}
