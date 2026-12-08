import java.util.Scanner;

public class MaxOccur {
    public static void main(String[] args) {
        int arr[] = ArrayUtility.inputarray();
        Scanner sc = new Scanner(System.in);

        System.out.print("enter your number you want to check : ");
        int usernum = sc.nextInt();
//        int count = countOccurrences(arr, usernum);
        int count = 0;
        for (int num : arr){
            if(usernum == num){
                count++;
            }
        }
        System.out.println("the number you want to check is "+count+" times in the array");
    }

//    public static int countOccurrences(int[] arr, int element){
//        int occ = 0;
//        for (int num : arr){
//            if(num == element){
//                occ++;
//            }
//        }
//        return occ;
//    }
}
