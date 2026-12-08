import java.util.Arrays;
import java.util.Scanner;
public class MergeSort {
    static int[] mergesort(int[] arr){
        if(arr.length == 1){
            return arr;
        }

        int mid = arr.length/2;

        int[] left = mergesort(Arrays.copyOfRange(arr,0,mid));
        int[] right = mergesort(Arrays.copyOfRange(arr,mid, arr.length));

        return merge(left,right);
    }

    static int[] merge(int[] first, int[] second){
        int i = 0;
        int j = 0;
        int k = 0;
        int[] mix = new int[first.length + second.length];
        while(i < first.length && j < second.length){
            if(first[i] < second[j]){
                mix[k] = first[i];
                i++;
            }
            else{
                mix[k] = second[j];
                j++;
            }
            k++;
        }

        while(i < first.length){
            mix[k] = first[i];
            i++;
            k++;
        }

        while(j < second.length){
            mix[k] = second[j];
            j++;
            k++;
        }

        return mix;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter the size : ");
//        int n = sc.nextInt();
//        System.out.print("Enter your array : ");
//        int [] arr = new int[n];
//        for (int i = 0; i < n; i++){
//            arr[i] = sc.nextInt();
//        }
        int [] arr = {8,3,4,12,5,6};
        arr = mergesort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
