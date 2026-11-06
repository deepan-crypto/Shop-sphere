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
    
    }