package SMS.studentManagementSystem;


class Student{
    private String name;
    private int rollNumber;
    private String standard;
    private String teacher;

    Student(){}
    Student(String name, int rollNumber, String standard, String teacher){
        this.name = name;
        this.rollNumber = rollNumber;
        this.standard = standard;
        this.teacher = teacher ;
    }

    public String getName() {
        return name;
    }
    public int getRollNumber() {
        return rollNumber;
    }
    public String getStandard() {
        return standard;
    }
    public String getTeacher() {
        return teacher;
    }

    
}





