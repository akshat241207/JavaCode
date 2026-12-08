import java.util.Scanner;
import java.util.Random;
public class random_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Random number between 1 to 100");
        Random rand = new Random();
        int randNum = rand.nextInt(100);
        int UserNum;
        int no_of_guess = 0;
        do{
            System.out.println("Guess the number : ");
            UserNum = sc.nextInt();
            if(UserNum > randNum){
                System.out.println("Lower number please");
            }
            else if(UserNum < randNum){
                System.out.println("Higher number please");
            }
            else{
                System.out.println("Congrat");
            }
            no_of_guess++;
        }while(UserNum != randNum);
        System.out.println("you have guessed the random number");
        System.out.println("you guessed the number in "+no_of_guess+" guesses");
    }
}
