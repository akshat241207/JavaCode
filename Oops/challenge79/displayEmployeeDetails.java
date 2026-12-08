package challenge79;

public class displayEmployeeDetails {
    public static void main(String[] args) {
        Employee emp = new Employee("AkshatKasera",21,60000);
        System.out.println(emp.getName()+" "+emp.getAge()+" "+emp.getSalary());
        System.out.println(emp.getEmployeeDetails());

    }

}
