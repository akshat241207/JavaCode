import java.util.Scanner;
public class check_prime {
    private static boolean prime(int number){
        boolean isprime = true;

        if(number <= 1){
            isprime  = false;
        }

        for(int i = 2; i < number - 1; i++){
            if(number % i == 0){
                isprime = false;
                break;
            }
        }
        return isprime;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number :");
        int number = sc.nextInt();

        if(prime(number)){
            System.out.println("Given number is a prime");
        }
        else{
            System.out.println("Given number is not a prime");
        }
    }
}
