import java.util.Scanner;

public class Bubble {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the size of the array : ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.print("enter the element of the array : ");
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
//        bubble(arr);
//        selection(arr);
//        insertion(arr);
        countingsort(arr);
        printarr(arr);

    }

    public static void bubble(int arr[]){
        for (int turn = 0; turn < arr.length-1; turn++){
            for (int j = 0; j < arr.length - 1 - turn; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    public static void selection(int arr[]){
        for(int i = 0; i < arr.length - 1; i++){
            int min = findMax(arr);
            int minidx = -1;
            for(int j = i; j <= arr.length-1; j++){
                if(min > arr[j]){
                    min = arr[j];
                    minidx = j;
                }
            }
            int temp = arr[minidx];
            arr[minidx] = arr[i];
            arr[i] = temp;
        }
    }

    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static void insertion(int arr[]){
        for(int i = 1; i < arr.length; i++){
            int j = i;
            while(j >= 1 && arr[j] < arr[j -1]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;
            }
        }
    }

    public static void countingsort(int arr[]){
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++){
            largest = Math.max(largest, arr[i]);
        }
        int count[] = new int[largest+1];
        for (int i = 0; i <arr.length; i++){
            count[arr[i]]++;
        }
//        sorting
        int j = 0;
        for (int i = 0; i < count.length; i++){
            while(count[i] > 0){
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }
//    int i = 0; i < count.length; i++
//    int i = count.length - 1; i >= 0; i--
    public static void printarr(int arr[]){
        for (int i = 0; i < arr.length; i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
    }
}
