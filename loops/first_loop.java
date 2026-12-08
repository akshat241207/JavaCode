import java.util.Scanner;

public class first_loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number : ");
        int a = sc.nextInt();
        int i = 1;
        while (i != 11){
            System.out.println(a +" x "+ i +" = "+ a * i);
            i++;
        }
    }
}
