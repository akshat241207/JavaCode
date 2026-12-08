import java.util.Scanner;
public class first_code {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("enter your age :");
        int age = sc.nextInt();

        if(age >= 18){
            System.out.println("Adult");
        }
        else{
            System.out.println("Not Adult");
        }
    }
}
