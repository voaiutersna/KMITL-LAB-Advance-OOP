/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab06;

/**
 *
 * @author puttipong
 */
public class Programmer extends Employee{
    private int happiness;
    public int getHappiness(){
        return this.happiness;
    }
    public void setHappiness(int happiness){
        this.happiness = happiness;
    }
    public void coding(String str){
        if (super.getEnergy()>=30){
            System.out.println("Your code is "+str); 
        }else{
            System.out.println("Error Error Error");
        }
        super.setEnergy(super.getEnergy()-30);
        this.setHappiness(this.getHappiness()-30);  
        
//        แสดงข้อความ "Your code is [ค่าพารามิเตอร์ str]"
//        ลดค่าแอททริบิวท์ energy ลง 30
//        ลดค่าแอททริบิวท์ happiness ลง 30
    }
    public void coding(char str){
        if (super.getEnergy()>=30){
            System.out.println("Your code is "+str); 
        }else{
            System.out.println("Error Error Error");
        }
        super.setEnergy(super.getEnergy()-30);
        this.setHappiness(this.getHappiness()-30); 
    }
    
}
