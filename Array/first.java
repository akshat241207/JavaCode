import java.util.Arrays;

public class first {
    public static void main(String[] args) {
//        int [] arr = new int[5];
//        arr[0] = 24;
//        arr[1] = 25;
//        arr[2] = 35;
//        arr[3] = 1;
//        arr[4] = 75;

        int [] arr = {24,25,35,1,75};
        int i = 0;
        while (i < arr.length){
            System.out.print(arr[i]+" ");
            i++;
        }


        System.out.println();


        String[] strArr = new String[5];
        strArr[0] = "My string";
        strArr[1] = "Akshat"; 

        String[] newStrArr = {"Akshat","Aryika","Shreya"};
        System.out.print(strArr[0]);
    }
}
