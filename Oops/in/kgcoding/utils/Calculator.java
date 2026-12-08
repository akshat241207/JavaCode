package in.kgcoding.utils;

import in.kgcoding.in.kgcoding.geometry.Circle;
import in.kgcoding.in.kgcoding.geometry.Rectangle;
import org.w3c.dom.ls.LSOutput;

public class Calculator {
    public static void main(String[] args) {
        Circle cir = new Circle(5.5);
        Rectangle rec= new Rectangle(5,6);

        double cirarea = Math.PI * Math.pow(cir.radius, 2);
        double recarea = rec.length * rec.breadth;

        System.out.println(cirarea);
        System.out.println(recarea);

    }

}
