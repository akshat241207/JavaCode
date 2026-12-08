package Inheritance;

public class InheritanceTest {
    public static void main(String[] args) {
        Vehicle vh = new Vehicle();
        TwoWheeler tw = new TwoWheeler();
        vh.commute();
        tw.commute();
    }

}
