import java.util.Scanner;

public class reverse_digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your number : ");
        int num = sc.nextInt();

        int reverse = reverse(num);
        System.out.print("reverse of your number is : "+reverse);
    }
    public static int reverse(int num){
        int newNum = 0;
        while(num > 0){
            int digit = num % 10;
            newNum = newNum * 10 + digit;
            num = num / 10;
        }
        return newNum;
    }
}
