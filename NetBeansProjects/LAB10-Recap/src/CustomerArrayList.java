/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
import java.util.*;

public class CustomerArrayList {
    private String firstName;
    private String lastName;
    private ArrayList<Account> acct;
    
    public CustomerArrayList(){
        acct = new ArrayList<>();
    }
    public CustomerArrayList(String firstName, String lastName){
        acct = new ArrayList<>();
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public String toString() {
        return "Customer{" + "firstName=" + firstName + ", lastName=" + lastName + ", acct=" + acct + ", numOfAccount=" + this.getNumOfAccount() + '}';
    }
    
    public Account getAccount(int index){
        if (index < 0 || index >= this.getNumOfAccount()){
            System.out.println("Wrong inedx");
            return null;
        }
        return this.acct.get(index);
    }
    
    public void addAccount(Account ac){
        this.acct.add(ac);
    }
    public int getNumOfAccount(){
        return this.acct.size();
    }
}
