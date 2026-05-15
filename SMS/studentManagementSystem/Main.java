package SMS.studentManagementSystem;

class Main{

    public static String currentTeacher ;
    public static void main(String[] args) {
        
        Authentication auth = new Authentication();
        StudentRegister stu = new StudentRegister();
            while(true){
                LOG.info(Utility.printCurrentLine(), "main menu");
                LOG.info(Utility.printCurrentLine(), "1.Press 1 to start.");
                LOG.info(Utility.printCurrentLine(), "2.press 2 to exit.");
                int option = Utility.getIntInput();
                
                if (option == 1){
                    while(true){
                        LOG.info(Utility.printCurrentLine(), "1. signUP");
                        LOG.info(Utility.printCurrentLine(), "2. signIN");
                        LOG.info(Utility.printCurrentLine(), "3. exit");
                        option = Utility.getIntInput();
                        Utility.lineEater();
                        if(option == 1){
                            auth.signUP();
                        }else if(option == 2){
                            boolean isTrue = auth.signIN();
                            currentTeacher = auth.currentTeacher;
                            while(isTrue){
                                LOG.info(Utility.printCurrentLine(), "1.view registered Students.");
                                LOG.info(Utility.printCurrentLine(), "2.register new student");
                                LOG.info(Utility.printCurrentLine(), "3.delete student.");
                                LOG.info(Utility.printCurrentLine(), "4.logout");
                                option = Utility.getIntInput();
                                Utility.lineEater();
                                if(option == 1){
                                    stu.showStudent();
                                }else if (option == 2){
                                    stu.register();
                                }else if (option == 3){
                                    stu.deleteStu();
                                }else if(option == 4){
                                    LOG.info(Utility.printCurrentLine(), "---user logged out---");
                                    break;
                                }
                            }
                        }else if (option == 3) {
                            LOG.info(Utility.printCurrentLine(), "---thank you . visit again---");
                            System.exit(0);
                        }
                    }
                }else if(option == 2){
                    LOG.info(Utility.printCurrentLine(), "---thank you . visit again---");
                    break;
                }
            }
    }
}