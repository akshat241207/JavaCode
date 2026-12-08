import java.util.Scanner;

public class even_odd_bitwise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your number : ");
        int num = sc.nextInt();

        if((num & 1) == 0){
            System.out.print("Given number is even");
        }
        else{
            System.out.print("Given number is odd");
        }
    }
}
