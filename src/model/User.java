package model;
public class User{
    private int userId;
    private String name;
    private String email;
    private String password;

  public User(int userId,String name,String email,String password){
        this.userId=userId;
        this.name=name;
        this.email=email;
        this.password=password;
        
    }
    public void displayUser(){
        System.out.println("User Id :"+userId);
        System.out.println("Name :"+name);
        System.out.println("Email :"+email);
       // System.out.println("Password :"+password);


    }

    public int getUserId(){
        return userId;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }

}