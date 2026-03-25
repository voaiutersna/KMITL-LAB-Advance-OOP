/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
class Account{
    public double balance;
    public String name;
    
    public Account(){
        
    }
    public Account(double balance,String name){
        this.name = name;
        this.balance = balance;
    }
    
    public void deposit(double b){
        if (this.balance >= 0){
            System.out.println(b+" bath is deposited at "+this.name+"." );
            this.balance += b;
        }else{
            System.out.println("The balance variable must be greater than or equal to zero.");
        }
    }
    public double withdraw(double b) throws WithdrawException {
        System.out.println(b+" bath is withdraw from "+this.name+" and your credit balance is "+this.balance+".");
        if (this.balance >= b){
            if (b>=0){
                this.balance -= b;
                return b;
            }else{
                throw new WithdrawException("Cant input negative number!!!");
            }
        }else{
            throw new WithdrawException("Account "+this.name+" has not enough money!!!");
        }
    }
    public void showAccount(){
        System.out.println("In "+this.name+" account, there is a balance equal to "+this.balance+" baht.");
    }
}
