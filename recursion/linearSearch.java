import java.util.Scanner;
public class linearSearch {
    private static boolean search(int [] arr, int target, int i){
        if(i == arr.length){
            return false;
        }
        return (arr[i] == target) || search(arr, target, i+1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int[] arr = new int[5];
        int target = 18;
        int i = 0;
//        System.out.println("Enter your array : ");
//        for (int j = 0; j < 5; j++){
//            arr[j] = sc.nextInt();
//        }
//        linearSearch ls = new linearSearch();
        int[] arr = {3,2,1,18,9};
        if(search(arr, target, i)){
            System.out.println("The element you want to search is present in the array");
        }
        else{
            System.out.println("The element you want to search is not present in the array");
        }
    }
}
