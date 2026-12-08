import java.util.Scanner;

public class return_loop {
    public static void greek(){
        System.out.println("welcome to the calculator");
    }
    public static int add(){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your number : ");
        int number = sc.nextInt();
        return number;
    }
    public static void main(String[] args) {
        greek();
        int first = add();
        int second = add();
        int sum = first + second;
        System.out.print("Sum of the two number is : "+sum);
    }
}
