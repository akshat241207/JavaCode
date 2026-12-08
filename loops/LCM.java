import java.util.Scanner;

public class LCM {
    public static int lcm(int first, int second){
        int i = 1;
        while(true){
            int factor = first * i;
            if(factor % second == 0){
                return factor;
            }
            i++;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your first number : ");
        int first_number = sc.nextInt();
        System.out.print("enter your second number : ");
        int second_number = sc.nextInt();

        int ans = lcm(first_number,second_number);
        System.out.print("the lcm of the given number "+first_number+" and "+second_number+" is "+ans);
    }
}
