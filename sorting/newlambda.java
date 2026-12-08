interface Myinterface{
    String reverse(String n);
}
public class newlambda {
    public static void main(String[] args) {
        Myinterface abc = (str) -> {
            String result = "";
            for (int i = str.length()-1; i >= 0; i--){
                result = result + str.charAt(i);
            }
            return result;};
        System.out.println("Lambda reverse = " + abc.reverse("Lambda"));

    }
}
