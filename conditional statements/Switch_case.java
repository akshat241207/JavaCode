import java.util.Scanner;

public class Switch_case {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("enter your number :");
        int a = sc.nextInt();

        switch(a){
            case 1:System.out.println("hello");
            break;
            case 2:System.out.println("hi");
            break;
            case 3:System.out.println("bye");
            break;
            default :System.out.println("invalid number");
        }

    }
}
