interface Funcinterface{
    void abstractFun(int x);
}
public class lambdaEx {
    public static void main(String[] args) {
        Funcinterface f = (int x)-> System.out.println(2*x);
        f.abstractFun(5);
    }
}
