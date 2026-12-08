package in.kgcoding;

public class AccessTest {
    public static void main(String[] args) {
        Car car = new Car();
        car.color = "Red";
        car.model = "Swift";
        car.costOfPurchase = 250;
        System.out.println(car);


        Car oldcar = new Car("Black","BMW",12,10);
        System.out.println(oldcar);
    }
}
