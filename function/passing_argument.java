public class passing_argument {
    public static void main(String[] args){
        intro("Rahul",35);
        intro("preeti",27);
        intro("deepak",20);
    }

    public static void intro(String name, int age){
        System.out.println("Hello "+name+" your age is "+age);
    } 
}
