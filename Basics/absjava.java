interface Animal{
    public abstract void sound();
}
class Dog implements Animal{
    public void sound(){
        System.out.print("Woof");
    }
}

public class absjava {
    public static void main(String[] args) {
        Animal obj = new Dog();
        obj.sound();
    }
}
