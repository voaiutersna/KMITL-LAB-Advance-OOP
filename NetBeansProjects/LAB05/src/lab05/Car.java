/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab05;

/**
 *
 * @author puttipong
 */
public class Car extends Vehicle{
    private String typeEngine;
    public String getTypeEngine(){
        return this.typeEngine;
    }
    public void setCarInfo(int s, String t, String y){
        super.setFuel(s);
        super.setTopSpeed(t);
        this.typeEngine = y;
    }
    public void setTypeEngine(String t){
        this.typeEngine = t;
    }
    public void move(){
        if (super.getFuel() >= 50){
            super.setFuel(super.getFuel()-50);
            System.out.println("Move.");
        }else{
            System.out.println("Please add fuel.");
        }
    }
    public void showCarInfo(){
        System.out.println("Car engine is "+this.typeEngine+".");
        System.out.println("Fuel is "+super.getFuel()+" litre and Top Speed is "+super.getTopSpeed()+" m/s.");
    }
}
