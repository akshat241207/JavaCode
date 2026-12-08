import java.util.Scanner;

public class ternary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter your first number :");
        int num1 = sc.nextInt();
        System.out.print("emter your second number :");
        int num2 = sc.nextInt();

        int greaterNumber = num1 > num2 ? num1 : num2;
        System.out.println(greaterNumber + " is greater");
    }
}
