interface function1{
    void showf1();
}
class F1 implements function1{
    public void showf1() {
        System.out.println("I am the definition of interface single function.");
    }
}
public class functional {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        F1 f=new F1();
        f.showf1();
    }

}