import java.util.Scanner;

public class first {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
//        System.out.println("Enter your number :");
//        int a = input.nextInt();
//        System.out.println(a);

        System.out.println("Enter your name :");
        String name = input.nextLine();
        System.out.println(name);
        System.out.print("Enter your first number :");
        int a = input.nextInt();
        System.out.print("Enter your second number :");
        int b = input.nextInt();
        int c = a + b;
        System.out.print("The sum is :"+c);


    }
}
