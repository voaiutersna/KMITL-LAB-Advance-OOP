/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
import java.util.ArrayList;

public class Bank {
    //ArrayList
    //private ArrayList<Account> acct = new ArrayList<Account>();
    
    //List
    private Account acct[];
    private int numAcct = 0;
    
    public Bank(){
        acct = new Account[10];
    }
    
    public void addAccount(Account ac){
        if (numAcct >= acct.length){
            System.out.println("Full of account");
            return;
        }
        int index = numAcct;
        acct[index] = ac;
        this.numAcct += 1;
    }
    
    public Account getAccount(int index){
        if (index >= numAcct) {
            System.out.println("Not have account in this index");
            return null;
        }
        return acct[index];
    }
    public int getNumAccount(){
        return this.numAcct;
    }
}
