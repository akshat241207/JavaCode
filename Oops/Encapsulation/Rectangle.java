package Encapsulation;

public class Rectangle {
    private int length;
    private int breadth;

    public void setLength(int length){
        this.length = length;
    }
    public void setBreadth(int breadth){
        this.breadth = breadth;
    }

//    public int getLength(){
//        return length;
//    }
//    public int getBreadth(){
//        return breadth;
//    }
    public void draw(){
        System.out.println("Drawing a Rectangle");
    }

    public void printArea(){
        System.out.println("Area is : " + (length * breadth));
    }
}
