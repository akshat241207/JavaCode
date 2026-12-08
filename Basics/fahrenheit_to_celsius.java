import java.util.Scanner;

public class fahrenheit_to_celsius {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your fahrenheit : ");
        float fahrenheit = sc.nextFloat();
        float celsius = (fahrenheit-32) * 5/9;

        System.out.print("The celsius is : "+celsius);

    }
}
