import java.util.Scanner;

public class positive_negative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number : ");
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("your number is positive");
        }
        else if(num == 0){
            System.out.println("your number is zero");
        }
        else {
            System.out.println("your number is negative");
        }
    }
}
