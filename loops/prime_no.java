import java.util.Scanner;

public class prime_no {
    public static boolean prime(int num){
        int i = 2;
        while(i < num){
            if(num % i == 0){
                return false;
            }
            i++;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your number : ");
        int num = sc.nextInt();
        boolean prime = prime(num);
        if(prime){
            System.out.print("your number is prime");
        }
        else{
            System.out.print("your number is not prime");
        }
    }
}
