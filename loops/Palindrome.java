import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your number : ");
        int num = sc.nextInt();

        boolean isPalindrome = isPalindrome(num);
        if(isPalindrome){
            System.out.print("your number is a palindome");
        }
        else{
            System.out.print("your number is not a palindorme");
        }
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

    public static boolean isPalindrome(int num){
        int reverse = reverse(num);
        return num == reverse;
    }
}
