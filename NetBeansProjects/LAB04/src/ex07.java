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
    public void deposit(double b){
        if (this.balance >= 0){
            this.balance += b;
        }else{
            System.out.println("The balance variable must be greater than or equal to zero.");
        }
    }
    public double withdraw(double b){
        if (this.balance > b){
            if (b>=0){
                this.balance -= b;
                return b;
            }else{
                System.out.println("The balance variable must be greater than or equal to zero");
                return 0;
            }
        }else{
            System.out.println("Your account balance is insufficient.");
            return 0;
        }
    }
    public void showInfo(){
        System.out.println("In "+this.name+" account, there is a balance equal to "+this.balance+" baht.");
    }
}

class MyDate{
    public int day;
    public int month;
    public int year;
    public void showDate(){
        System.out.println(this.day+"/"+this.month+"/"+this.year);
    }
}

class Customer{
    public String name;
    public MyDate DOB;
    public Account acct;
}

public class ex07 {
    public static void main(String[] args) {
        Customer c = new Customer();
        c.name = "Taravichet";

        MyDate dob = new MyDate();
        dob.day = 8;
        dob.month = 11;
        dob.year = 2023;

        Account acct = new Account();
        acct.name = c.name;
        acct.balance = 500;

        c.DOB = dob;
        c.acct = acct;

        System.out.println("My name is " + c.name + ".");

        c.acct.showInfo();
        c.DOB.showDate();

        c.acct.deposit(500);
        c.acct.showInfo();
        c.acct.withdraw(3000);
        c.acct.showInfo();
    }
}
