public class Driver {

    static int minaggeForDriving = 18;

    String name;
    String dateOfLicense;


    public static void main(String[] args) {
//        Car mycar = new Car();
//        mycar.addfuel(6);
//        mycar.drive();
//        mycar.drive();
//        mycar.drive();
//        mycar.addfuel(2);
//        mycar.drive();
//        System.out.println(mycar.getCurrentfuelLevel());


//        Driver myDriver = new Driver();
//        myDriver.dateOfLicense = "1/JAN/2024";
//        System.out.println(minaggeForDriving);
        System.out.println(Driver.minaggeForDriving);

        Car swift = new Car("red");
        Car thar = new Car();
//        swift.addfuel(6);
        Car startedCar = swift.start();
        startedCar.drive();
        System.out.println(swift.color);

    }
}
