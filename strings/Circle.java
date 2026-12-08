class Circle {
    double radiusInMm;

    public Circle(double radiusInMm) {
        this.radiusInMm = radiusInMm;
    }

    double getCircumference(){
        return 2 * radiusInMm * Math.PI;
    }

    double getArea(){
        return Math.PI * Math.pow(radiusInMm,2);
    }

    public static void main(String[] args) {
        Circle cr = new Circle(5);
        System.out.println((int)cr.getCircumference());
        System.out.println((int)cr.getArea());
    }
}
