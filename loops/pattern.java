public class pattern {

    public static void pattern(){
        int row = 1;
        while(row <= 5){
            int j = 1;
            while(j <= row){
                System.out.print("* ");
                j++;
            }
            row++;
            System.out.println();
        }
    }
    public static void main(String[] args) {
    pattern();
    }
}
