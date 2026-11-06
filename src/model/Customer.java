package model;
public class Customer extends User{
    private String address;
    private String phoneNumber;

    public Customer(int userId,String name,String email,String password,String address,String phoneNumber){
        super(userId,name,email,password);
        this.address=address;
        this.phoneNumber=phoneNumber;
    }


    public void displayCustomer(){
        System.out.println("user Id :"+getUserId());
        System.out.println("name :"+ getName());
        System.out.println("email :"+ getEmail());
        System.out.println("Address :"+ address);
        System.out.println("Phone Number :"+ phoneNumber);
    
    }   
    @Override
    public void displayRole(){
    System.out.println("I am a Customer");
}
    
    }







/*
    The super() keyword in Java is a special reference variable used to invoke the constructor of a parent class (superclass) from within a child class (subclass) constructor.
Its primary purpose is to ensure that a parent object is fully and properly initialized before the child object builds upon it.


• Initializes Parent Fields: If a parent class requires specific data to initialize its fields, the child class uses super(arguments) to pass that data upward.
• Enforces the Order of Creation: In Java, a child cannot exist without its parent. super() guarantees that the parent class's constructor executes before the child class's constructor logic runs.
• Prevents Code Duplication: Instead of rewriting initialization code for inherited fields inside the child class, you delegate that setup to the parent class.

*/