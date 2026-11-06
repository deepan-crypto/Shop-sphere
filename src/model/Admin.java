package model;
public class Admin extends User {
    private String department;
private String designation;
    public Admin(int userId,String name,String email,String password,String department,String designation){
        super(userId,name,email,password);
        this.department=department;
        this.designation=designation;
    }

    @Override
    public void displayRole() {
        System.out.println("I am an Admin");
    }
}