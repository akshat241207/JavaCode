import java.util.Scanner;

public class switch_java {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("enter your day : ");
        int days = input.nextInt();

//        oldswitch(days);
         newswitch(days);
    }

    public static void oldswitch(int days){
        switch (days){
            case 1:
                System.out.print("Monday");
                break;
            case 2:
                System.out.print("Tuesday");
                break;
            case 3:
                System.out.print("Wednesday");
                break;
            case 4:
                System.out.print("Thursday");
                break;
            case 5:
                System.out.print("Friday");
                break;
            case 6:
                System.out.print("Saturday");
                break;
            case 7:
                System.out.print("Sunday");
                break;
            default:
                System.out.print("Wrong input days");
                break;
        }
    }


    public static void newswitch(int day){
        String daystr = switch (day){
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            default -> "Wrong input day";
        };
        System.out.println(daystr);
    }
}
