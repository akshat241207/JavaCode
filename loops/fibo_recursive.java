import java.util.Scanner;

public class fibo_recursive {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number : ");
        int num = sc.nextInt();

        System.out.println("Fibonacci Series:");

        for (int i = 0; i < num; i++) {
            System.out.print(fibo(i)+" ");
        }

    }

    public static int fibo(int num){
//        System.out.print(".");
        if (num == 0) {
            return 0;
        } else if (num == 1) {
            return 1;
        } else {
            return fibo(num - 1) + fibo(num - 2);
        }
    }
}
