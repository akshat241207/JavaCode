import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your number : ");
        int num = sc.nextInt();
        boolean isArmstrong = isArmstrong(num);
        if(isArmstrong){
            System.out.print("The number is Armstrong");
        }
        else{
            System.out.print("The number is not Armstrong");
        }
    }

    public static boolean isArmstrong(int num){
        int original = num;
        int digit = countDigits(num);
        int sum = 0;

        while(num > 0){
            int newNum = num % 10;
            sum = sum + (int)Math.pow(newNum,digit);
            num = num / 10;
        }
        return sum == original;
    }


    public static int countDigits(int num) {
        int count = 0;
        while (num > 0) {
            count++;
            num /= 10;
        }
        return count;
    }
}
