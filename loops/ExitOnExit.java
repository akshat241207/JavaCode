import java.util.Scanner;

class ExitOnExit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print("Enter your command : ");
            String command = sc.next();

            if(command.equals("exit") || command.equals("Exit")){
                break;
            }
        }
        System.out.println("You have succesfully exited");
    }
}
