import java.util.Scanner;

public class sumOfpostiveNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of the array : ");
        int size = sc.nextInt();
        System.out.println("enter the element of the array : ");
        int[] arr = new int[size];
        for (int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }

        int sum = 0;
        for (int num : arr){
            if(num < 0){
                continue;
            }
            sum = sum + num;
        }
        System.out.println("the sum of the positive number is : "+sum);
    }
}
