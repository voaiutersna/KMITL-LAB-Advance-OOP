/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
public class Customer {
    private String firstName;
    private String lastName;
    private Account acct[];
    private int numOfAccount = 0;
    
    public Customer(){
        acct = new Account[5];
    }
    public Customer(String firstName, String lastName){
        acct = new Account[5];
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public String toString() {
        return "Customer{" + "firstName=" + firstName + ", lastName=" + lastName + ", acct=" + acct + ", numOfAccount=" + numOfAccount + '}';
    }
    
    public Account getAccount(int index){
        if (index >= this.numOfAccount){
            System.out.println("Wrong index");
            return null;
        }
        return this.acct[index];
    }
    
    public void addAccount(Account ac){
        if (this.numOfAccount >= this.acct.length){
            System.out.println("Max of account.");
            return;
        }
        acct[this.numOfAccount] = ac;
        this.numOfAccount += 1;
    }
    public int getNumOfAccount(){
        return this.numOfAccount;
    }
    
    
}
