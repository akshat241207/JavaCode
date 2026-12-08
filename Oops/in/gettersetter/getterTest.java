package in.gettersetter;

import org.w3c.dom.ls.LSOutput;

public class getterTest {
    public static void main(String[] args) {
        Car car = new Car("navyBlue","Maruti",24,680);
        System.out.println(car.getColor() +" "+ car.getModel());


    }
}
