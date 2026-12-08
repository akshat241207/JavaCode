import java.util.Scanner;

public class sum_of_odd {
    public static void main(String[] args) {
        System.out.print("Enter the number : ");
        odd();
        System.out.println();
        sum();
    }
    public static void sum(){
        System.out.print("enter your number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int number = 0;
        for (int i = 1; i <= n; i++){
            number = number + i;
        }
            System.out.print("the sum of the given number is : "+number);
    }
    public static void odd(){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = 0;
        for(int i = 1; i <= num; i++){
            if(i % 2 != 0){
                sum = sum + i;
            }
        }
        System.out.print("the sum of the odd number is : "+ sum);

    }
}
