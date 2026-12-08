import java.util.Scanner;

public class ArrayUtility {
    public static int[] inputArray(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter the number of element : ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        System.out.print("Please enter the element of the array : ");
        int i = 0;
        while(i < size){
            arr[i] = sc.nextInt();
            i++;
        }
        return arr;
    }
}
