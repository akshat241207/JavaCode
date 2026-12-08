import java.util.Scanner;

public class prime_for {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number : ");
        int num = sc.nextInt();

        System.out.println("Your number is "+(isPrime(num) ? "Prime" : "Not Prime"));
    }

    public static boolean isPrime(int num){
        for(int i = 2; i < num; i++){
            if(num % i == 0){
                return false;
            }
        }
        return true;
    }
}
