import java.util.Scanner;

public class program_challenge {
    public int min(int num1, int num2){
        return num1 < num2 ? num1:num2;
    }

    public void even_odd(int num1){
        String ans = num1 % 2 == 0 ? "Even":"Odd";
        System.out.println("First Number is : "+ans);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your first number :");
        int num1 = input.nextInt();
        System.out.print("Enter your second number :");
        int num2 = input.nextInt();

//        here we are not creating a method using static keyword that's why
//        we have to create a object of the class here non-static class do not
//        allow us to class directly.
        program_challenge pg = new program_challenge();

        int ans = pg.min(num1,num2);
        System.out.println("Minimun number is : "+ans);

        pg.even_odd(num1);
    }
}
