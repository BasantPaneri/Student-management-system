package SMS.studentManagementSystem;


class StudentRegister{
    Student[] students = new Student[40];
    int stuCount = 0;


    public void register(){
        String name = Utility.getStringInput("name");
        int rollNumber = stuCount + 101;

        String standard = Utility.getStringInput("standard");
        students[stuCount++] = new Student(name, rollNumber, standard, Main.currentTeacher);
        LOG.info(Utility.printCurrentLine(), "---New Student Registered---");
    }

    public void showStudent(){
        
        if (stuCount == 0) {
            LOG.info(Utility.printCurrentLine(), "---No Student Registered---");
            return;
        }
            
        LOG.info(Utility.printCurrentLine(), "--- Registered Students ---");

        for (int i = 0 ; i < stuCount ; i++){
            Student s = students[i];
            if(s.getTeacher().equals(Main.currentTeacher))
            LOG.info(Utility.printCurrentLine(), "name : " + s.getName() + " | rollNumber: " + s.getRollNumber() + " | standard: " + s.getStandard() + "| teacher " + s.getTeacher());
        }
    }

    public void deleteStu(){
        LOG.info(Utility.printCurrentLine(), "enter rollNumber to delete: ");
        int rollNumber = Utility.getIntInput();
        int index = -1;

        for(int i = 0 ; i < stuCount ; i++ ){
            if (students[i].getRollNumber() == rollNumber){
                index = i;
                break;
            }
        }
        if(index == -1){
            LOG.info(Utility.printCurrentLine(), "---Student not found---");
            return;
        }
        for (int i = index; i < stuCount - 1; i++) {
         students[i] = students[i + 1];
        }

        students[stuCount - 1] = null;
        stuCount--;
        LOG.info(Utility.printCurrentLine(), "---Student Deleted Successfully---");
    }
}