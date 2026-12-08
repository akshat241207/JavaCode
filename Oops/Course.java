class Course {
    String courseName;
    int enrollments;
    static int MaxCapacity = 5;
    String[] enrolledStudent;

    Course(String courseName){
        this.courseName = courseName;
        this.enrollments = 0;
        this.enrolledStudent = new String[MaxCapacity];
    }




    static void setMaxCapacity(int maxCapacity){
        Course.MaxCapacity = maxCapacity;
    }

    void enrollStudent(String studentName){
        if(enrollments < MaxCapacity){
        enrolledStudent[enrollments] = studentName;
        enrollments++;
        }
        else{
            System.out.println("course is full");
        }
    }

    void unenrollStudent(String studentName){
        System.out.println("student removed");
        enrolledStudent[enrollments] = studentName;
        enrollments--;
    }

    public static void main(String[] args) {
        Course add = new Course("MCA");
        add.courseName = "Java";
        add.enrollStudent("Akshat");
        add.enrollStudent("Aryika");
        add.enrollStudent("Shreya");
        add.enrollStudent("Kushagra");
        add.enrollStudent("Nikhil");
        add.enrollStudent("Abhishek");
        for(int i = 0; i < add.enrollments; i++){
            System.out.println(add.enrolledStudent[i]);
        }

    }
}
