interface myinterface{
    void method1();
    void method2();

}
class demo implements myinterface {
    public void method1(){
        System.out.println("Implementation of the java");
    }
    public void method2(){
        System.out.println("implementation of the c++");
    }
}
public class college_code {
    public static void main(String[] args) {
        myinterface A = new demo();
        A.method1();
        A.method2();
    }
}
