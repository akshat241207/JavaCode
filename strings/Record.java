
record Employee(int id, String firstName, String lastName){

}

public class Record {
    public static void main(String[] args) {
        //Creating objevct with default constructor
        Employee e1 = new Employee(1001,"Akshat","Kasera");
        Employee e2 = new Employee(1002,"Kushagra","Gupta");
        //auto generated getter method

        System.out.println(e1.id()+" "+e1.firstName()+" "+e1.lastName());
        System.out.println(e2.id()+" "+e2.firstName()+" "+e2.lastName());

        //auto generated toString() method
        System.out.println(e1.toString());
        System.out.println(e2.toString());

        System.out.println(e1.hashCode());
        System.out.println(e1.equals(e2));
    }
}
