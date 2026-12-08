class CarFinal {
    final int noOfwheels;
    final String models;
    final String engineInLiters;

    public CarFinal(int noOfwheels, String models, String engineInLiters) {
        this.noOfwheels = noOfwheels;
        this.models = models;
        this.engineInLiters = engineInLiters;
    }

    @Override
    public String toString() {
        return "Car Details = "+"Wheels : "+noOfwheels+", Model : "+models+", Engine : "+engineInLiters;
    }

    public static void main(String[] args) {
        CarFinal cf = new CarFinal(5,"LCS45","TURBO6.5");
        System.out.println(cf);
    }
}
