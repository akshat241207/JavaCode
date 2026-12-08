import java.util.Scanner;

public class ArrayUtility {
    public static int[] inputarray(){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your size of the array : ");
        int size = sc.nextInt();
        System.out.print("Enter your array element : ");
        int arr [] = new int[size];
        for (int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        return arr;
    }
}
