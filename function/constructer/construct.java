class A{
    int X;
    int Y;
    public A(int a, int b){
        this.X = a;
        this.Y = b;
        int c = a + b;
        System.err.println(c);
    }
}
public class construct {
    public static void main(String[] args){
        A a = new A(65,5);
    }
}
