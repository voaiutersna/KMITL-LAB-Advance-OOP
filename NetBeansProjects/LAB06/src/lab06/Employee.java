/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab06;

/**
 *
 * @author puttipong
 */
public class Employee {
    private static String nationality = "Thai";
    private String name;
    private Wallet wallet;
    private int energy;
    //method process
    public boolean equals(Employee e){
        if(this.name.equals(e.name)){
            return true;
        }else{
            return false;
        }
    }
    @Override
    public String toString(){
        String result = "My name is "+this.name+".\n"+"I have "+this.energy+" energy left.\nI have a balance of "+this.getWallet().getBalance()+" baht.";
        return result;
    }
    public boolean buyFood(Seller s){
        Food f = s.sell(this);
        if (f != null){
            this.eat(f);
            return true;
        }else{
            return false;
        }
        
    }
    public void eat(Food f){
        this.energy += Food.getEnergy();
    }
    //setter getter
    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name = name;
    }
    public Wallet getWallet(){
        return this.wallet;
    }
    public void setWallet(Wallet wallet){
        this.wallet = wallet;
    }
    public int getEnergy(){
        return this.energy;
    }
    public void setEnergy(int energy){
        this.energy = energy;
    }
    public static String getNationality(){
        return Employee.nationality;
    }
    public static void setNationality(String nationality){
        Employee.nationality = nationality;
    }
    
}
