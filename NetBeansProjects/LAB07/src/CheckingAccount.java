/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
public class CheckingAccount extends Account{
    private double credit;
    public CheckingAccount(){
        super(0.0,"");
        this.credit = 0.0;
    }
    public CheckingAccount(double balance, String name, double credit){
        super(balance,name);
        this.credit = credit;
    }
    public double getCredit(){
        return this.credit;
    }
    public void setCredit(double credit){
        if (credit >= 0){
            this.credit = credit;
            return;
        }
        System.out.println("Input number must be a positive integer.");
    }
    @Override
    public void withdraw(double a){  
        if(a <= 0){
            System.out.println("Input number must be a positive integer.");
            return;
        }
        if(super.getBalance() - a>=0){
            super.setBalance(super.getBalance()-a);
            System.out.println(a+" baht is withdrawn from "+super.getName()+" and your credit balance is "+this.credit+".");
        }
        else if((super.getBalance() - a < 0)&&(super.getBalance()-a+this.credit>=0)){
            double another_value = Math.abs(a - super.getBalance());
            super.setBalance(0.0);
            this.credit -= another_value;
            System.out.println(a+" baht is withdrawn from "+super.getName()+" and your credit balance is "+this.credit+".");
        }else if(super.getBalance() - a + this.credit< 0){
            System.out.println("Not enough money!");
        }
    }

    public void withdraw(String a){
        double num = Double.parseDouble(a);
        if(num <= 0){
            System.out.println("Input number must be a positive integer.");
            return;
        }
        if(super.getBalance() - num>=0){
            super.setBalance(super.getBalance()-num);
            System.out.println(a+" baht is withdrawn from "+super.getName()+" and your credit balance is "+this.credit+".");
        }else if((super.getBalance() - num < 0)&&(super.getBalance()-num+this.credit>=0)){
            double another_value = Math.abs(num - super.getBalance());
            super.setBalance(0.0);
            this.credit -= another_value;
            System.out.println(a+" baht is withdrawn from "+super.getName()+" and your credit balance is "+this.credit+".");
        }else if(super.getBalance() - num + this.credit< 0){
            System.out.println("Not enough money!");
        }
    }
    @Override
    public String toString(){
        return "The "+super.name+" account has "+super.balance+" baht and "+this.credit+" credits.";
    }
}
