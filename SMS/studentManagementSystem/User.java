package SMS.studentManagementSystem;

class User{

    String name;
    String email;
    String password;
    
    User(){}
    User(String name , String email , String password ){
        this.name = name;
        this.email = email;
        this.password = password;
    }
}