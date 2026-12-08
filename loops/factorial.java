import java.sql.SQLOutput;
import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter which no you want to find the factorial : ");
        int number = sc.nextInt();
        int ans = fact(number);
        System.out.print("The fact is : "+ans);

    }
    public static int fact(int n){
        int fact = 1;
        for (int i = 1; i <= n; i++){
            fact = fact * i;
        }
        return fact;
    }
}
