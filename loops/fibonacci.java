import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your number : ");
        int num = sc.nextInt();
        fibonacci(num);
    }
    public static void fibonacci(int num){
        int a = 0;
        int b = 1;
        System.out.print(a);
        System.out.print(" "+b);
        for (int i = 1; i <= num; i++){
            int sum = a + b;
            System.out.print(" "+sum);
            a = b;
            b = sum;
        }
    }
}
