import java.util.Scanner;

class print_month {

    public static String getMonthName(int monthName){
        String month = switch(monthName){
            case 1 -> "January";
            case 2 -> "February";
            case 3 -> "March";
            case 4 -> "April";
            case 5 -> "May";
            case 6 -> "June";
            case 7 -> "July";
            case 8 -> "August";
            case 9 -> "September";
            case 10 -> "Octuber";
            case 11 -> "November";
            case 12 -> "December";
            default -> "Wrong input number";
        };
        return month;
    }




    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your month number : ");
        int monthName = input.nextInt();
        String ans = getMonthName(monthName);
        System.out.print("Your month name is : "+ ans);
    }
}
