import java.util.Scanner;

public class logical {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Please enter your age : ");
        int age = sc.nextInt();
        System.out.print("Are you a female? (true/false) : ");
        boolean isFemale = sc.nextBoolean();
        
        if(age < 5){
            System.out.print("You got 75% discount");
        }
        else if (isFemale){
            System.out.println("You got 50% discount");
        }
        else if (age > 60 && !isFemale) {
            System.out.print("You got no discount");
        }
    }
}
