import java.util.ArrayList;

public class concatinated {
    public static void main(String[] args) {
        System.out.println('a' + 'b');
        System.out.println("a" + "b");
        System.out.println('a' + 3);
        System.out.println("kunal" +  new ArrayList<>());
        System.out.println("kunal" + new Integer(56));
        String ans = new ArrayList<>() + "" + new Integer(56);
        System.out.println(ans);
        System.out.println("a" + 'b');
        System.out.println('a' + 'b' + "c" + 'd');
        System.out.println("akshat"+"kasera");
        String firstName = "AKSHAT";
        String lastName = "KASERA";
        String fullName = firstName.concat("").concat(lastName);
        System.out.println(fullName);
    }
}
