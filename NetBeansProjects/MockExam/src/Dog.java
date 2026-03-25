/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
public class Dog extends Animal{
    public Dog(String name,int age){
        super(name,200,age);
    }
    public void Kick(Animal a){
        a.setPower(a.getPower()-10);
    }
    @Override
    public void eat(Food f){
        super.setPower(super.getPower()*2);
    }
}
