import java.util.Scanner;

public class factorial_recursive {

    public static long fact(int num){
        long result = 1;
        for(int i = 1; i<= num; i++){
            result = result * i;
        }
        return result;
    }

    public static long factorial(int num){
        System.out.println("The function is called for : "+ num);
        if(num == 1){
            return 1;
        }
        else{
            return num * factorial(num - 1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number : ");
        int num = sc.nextInt();
        long ans = factorial(num);
        System.out.print("The factorial of the given number is : " + ans);
    }
}
