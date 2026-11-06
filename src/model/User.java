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

    public void displayRole(){
    System.out.println("I am a User");
}

}




/*
Inheritance is a fundamental concept in Object-Oriented Programming (OOP) 
that allows a new class to acquire the properties (fields) and behaviors (methods) of an existing class.
 It establishes a parent-child relationship, enabling code reusability and hierarchical classifications.


 The primary purpose of the extends keyword is to build a child class (subclass) based on an existing parent class (superclass). It serves several key purposes:
*/