/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab06;

/**
 *
 * @author puttipong
 */
public class SeniorProgrammer extends Programmer{
    public void blame(Programmer p){
        p.setHappiness(p.getHappiness()-20);
        System.out.println(p.getName()+" in a bad mood");
    }
    @Override
    public void coding(String str){
        if (super.getEnergy()>=10){
            System.out.println("I'm coding about "+str); 
        }else{
            System.out.println("ZzZzZz");
        }
        super.setEnergy(super.getEnergy()-5);
        this.setHappiness(this.getHappiness()-5); 
    }
    @Override
    public void coding(char str){
        if (super.getEnergy() >= 10){
            System.out.println("I'm coding about "+ str); 
        } else {
            System.out.println("ZzZzZz");
        }
        super.setEnergy(super.getEnergy() - 5);
        this.setHappiness(this.getHappiness() - 5);
    }
    public void coding(String str, int num){
        for (int i = 0;i<num;i++){
            if (super.getEnergy()>=10){
                System.out.println("I'm coding about "+str); 
                super.setEnergy(super.getEnergy()-5);
                this.setHappiness(this.getHappiness()-5); 
            }else{
                System.out.println("ZzZzZz");
                super.setEnergy(super.getEnergy()-5);
                this.setHappiness(this.getHappiness()-5); 
            } 
        }
    }
    public void compliment(Programmer p){
        p.setHappiness(p.getHappiness()+20);
        System.out.println(p.getName()+" in a good mood");
    }
}
