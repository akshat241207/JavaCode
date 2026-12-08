package in.gettersetter;

public class Car {
    private String color;
    private String model;
    private double fuelLevel;
    private long costOfPurchase;

    public String getColor(){
        return color;
    }

    public void setColor(String color){
        if(color.equals("Yellow")){
            System.out.println("pagal hai kya");
        }
        else{
            this.color = color;
        }

    }

    public String getModel(){
        return model;
    }

    public Car(String color, String model, double fuelLevel, long costOfPurchase) {
        this.color = color;
        this.model = model;
        this.fuelLevel = fuelLevel;
        this.costOfPurchase = costOfPurchase;
    }
}
