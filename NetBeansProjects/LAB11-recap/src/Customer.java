/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
public class Customer extends Account{
    private String firstName;
    private String lastName;
    private Account acct;
    
    public Customer(){

    }
    public Customer(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    public Customer(String firstName, String lastName, CheckingAccount acct) {

        this.firstName = firstName;

        this.lastName = lastName;

        this.acct = acct;

    }

    @Override
    public String toString() {
        return "Customer{" + "firstName=" + firstName + ", lastName=" + lastName + ", acct=" + acct + ", numOfAccount=" + numOfAccount + '}';
    }
    
    public Account getAcct(){
        return this.acct;
    }

    
    
}
