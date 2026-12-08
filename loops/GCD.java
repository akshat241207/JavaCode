import java.util.Scanner;

public class GCD {

    public static int gcd(int num1, int num2){
        int gcd = 1;
        int i = 2;
        int least = least(num1,num2);
        while(i <= least){
            if(num1 % i == 0 && num2 % i ==0){
                gcd = i;
            }
            i++;
        }
        return gcd;
    }

    public static int least(int num1,int num2){
        if(num1 < num2){
            return num1;
        }
        else{
            return num2;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your First number : ");
        int first_number = sc.nextInt();
        System.out.print("Enter your Second number : ");
        int second_number = sc.nextInt();
        int ans = gcd(first_number,second_number);
        System.out.print("The gcd of the given number is : "+ans);
    }
}
