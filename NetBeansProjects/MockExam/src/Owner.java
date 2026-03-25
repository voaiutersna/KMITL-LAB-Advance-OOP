/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
public class Owner {
    protected final String name;
    protected Animal animal;
    public Owner(){
        this.name = "";
        this.animal = null;
    }
    public Owner(String name){
        this.name = name;
        this.animal = null;
    }
    public Owner(Animal animal){
        this.name = "";
        this.animal = animal;
    }
    public Owner(String name, Animal animal){
        this.name = name;
        this.animal = animal;
    }
    public String getName(){
        return this.name;
    }
    public void setAnimal(Animal animal){
        this.animal = animal;
    }
    public Animal getAnimal(){
        return this.animal;
    }
    public void feedFood(Food f){
        this.animal.setPower(this.animal.getPower()+f.getPower());
    }
    @Override
    public String toString(){
        return "Owner : name = "+this.name+", Animal : name = "+this.animal.getName()+", power = "+this.animal.getPower()+", age = "+this.animal.getAge();
    }
    public void protectOwnerFrom(Animal a){
        if (this.animal instanceof Pigeous){
            Pigeous p = (Pigeous) this.animal;
            p.wingAttack(a);
        }
        if (this.animal instanceof Dog){
            Dog d = (Dog) this.animal;
            d.Kick(a);
    }
    }
}
