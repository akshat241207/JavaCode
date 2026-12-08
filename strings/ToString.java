class ToString {
    String name;
    int age;
    int rollNumber;
    String house;

    public ToString(String name, int age, int rollNumber, String house) {
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
        this.house = house;
    }

    @Override
    public String toString() {
        return "Student Details:{name:" +name+ "" +
                ",age:" +age+ "" +
                ",roll number:" +rollNumber+ ",house:" +house+ "" +
                "}";
    }

    public static void main(String[] args) {
        ToString stu = new ToString("Akshat",20,001,"Unnao");
        System.out.println(stu);
    }
}
