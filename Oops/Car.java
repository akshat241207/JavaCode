public class Car {
    static int noOfCarsSold;
    int noOfwheels;
    String color;
    float maxspeed;
    float currenfuelInLiters;
    int noOfSeats;

    static{
        noOfCarsSold = 0;
        System.out.println("i am in static block");
    }
    {
        noOfCarsSold++;
        System.out.println("i am in init block");
    }


    Car(String color){
        noOfwheels = 4;
        this.color = color;
        maxspeed = 150;
        currenfuelInLiters = 2;
        noOfSeats = 5;
    }
    Car(){
        this("black");
        currenfuelInLiters = 5;
    }
    public Car start(){
        if(currenfuelInLiters == 0){
            System.out.println("car is out of fuel, can not start");
        }
        else if(currenfuelInLiters < 5){
            System.out.println("car is reverse mode please refuel");
        }
        else{
            System.out.println("car is started.. bruhhhhh..");
        }
        return this;
    }
    public void drive(){
            currenfuelInLiters--;
            System.out.println("car is driving");
    }

    public void addfuel(float fuel){
        currenfuelInLiters = currenfuelInLiters + fuel;
    }

    public float getCurrentfuelLevel(){
        return currenfuelInLiters;
    }
}
