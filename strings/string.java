public class string {
    public static void main(String[] args) {
        char arr[] = {'a','b','c','d','e'};
        String str = "abcd";
        String str2 = "abcd";
        String str3 = new String("abcd");
        if(str.equals(str3)){
            System.out.println("True");
        }
        else {
            System.out.println("False");
        }

        for (int i = 0;  i < arr.length; i++){
            System.out.println(arr[i]);
        }

        Float a = 453.1274f;
        System.out.printf("Formatted number is %.2f",a);
    }
}
