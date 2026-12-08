import java.util.Random;
import java.util.Scanner;

public class Random_guessing_while {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Random number between 1 to 100");
        Random rc = new Random();
        int randomNum = rc.nextInt(100);
        int userNum = -1;

        int noOfguesses = 0;
        while(userNum != randomNum){
            System.out.println("Guess the number : ");
            userNum = sc.nextInt();
            if(userNum > randomNum){
                System.out.println("Lower number please");
            }
            else if(userNum < randomNum){
                System.out.println("Higher number please");
            }
            else{
                System.out.println("congrat");
            }
            noOfguesses++;
        }
        System.out.println("you have guessed the number");
        System.out.println("You have guess the number in "+noOfguesses+" guesses");
    }
}
