import java.util.Scanner;

public class swap_twonumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your first number :");
        int a = sc.nextInt();
        System.out.print("Enter your second number :");
        int b = sc.nextInt();

        a = a + b;
        b = a - b;
        a = a - b;
        System.out.print("after swapping first number is : "+a+" and second number is : "+b);

    }
}
