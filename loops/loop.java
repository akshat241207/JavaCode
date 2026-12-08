import java.util.Scanner;
public class loop {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("enter your number :");
        int a = sc.nextInt();

        // for(int i = 1; i <= 10; i++){ 
        //     System.out.println(a+" X "+i+" = "+a*i);
        // }



        // int i = 1;
        // while(i <= 10){
        //     System.out.println(a+" X "+i+" = "+a*i);
        //     i++;
        // } 


        
        int i = 1;
        do{
            System.out.println(a+" X "+i+" = "+a*i);
            i++;
        }
        while(i<=10);

    }
}
