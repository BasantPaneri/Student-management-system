package SMS.studentManagementSystem;

class Authentication{
    User[] users = new User[50];
    int usercount = 0;
    boolean debbug = false;
    public String currentTeacher = null; 

        public void signUP(){
            String name = Utility.getStringInput("name");

            String email;
            while (true) {
                    email = Utility.getStringInput("email");
                    if (!email.matches("\\w*@gmail.*")){
                        LOG.info(Utility.printCurrentLine(),"invalid id, try again.");   
                        continue;
                    }
                    boolean exists = false;
                    for (int i = 0; i < usercount; i++) {
                        if (users[i].email.equals(email)) {
                            exists = true;
                            break;
                        }
                    }
                    if (exists) {
                        LOG.info(Utility.printCurrentLine(), "Email already registered.");
                    } else {
                        break;}
                }
            String password = Utility.getStringInput("Password");
            users[usercount++] = new User(name, email, password);
            LOG.info(Utility.printCurrentLine(),"---registration successfull---");
        }

        public boolean signIN(){
            int retry = 0;
            String email;
            while (retry < 3) {
                while (true) {
                    email = Utility.getStringInput("your email");
                    if(debbug)
                        LOG.debbug(Utility.printCurrentLine(),"Value of email: "+email);

                    if (email.matches("\\w*@gmail.*")){
                        break;
                    }else {
                        LOG.info(Utility.printCurrentLine(),"invalid id, try again.");
                    }
                }
                
                String password = Utility.getStringInput("password");
                boolean found = false;

                for (int i = 0 ; i < usercount; i++){
                    User u = users[i];

                    if(u.email.equals(email) && u.password.equals(password)){
                        LOG.info(Utility.printCurrentLine(),"WELCOME " + u.name);
                        currentTeacher = u.email;
                        found = true;
                        break;
                    }     
                }if (found) return true;

                retry++;
                    LOG.info(Utility.printCurrentLine(), "invalid input. \n"+ (3-retry) + " attempts left" );
                    
            }
            LOG.info(Utility.printCurrentLine(),"Too many failed attempts.");
            return false;
            
        }
}