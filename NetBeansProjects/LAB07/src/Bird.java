/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
public abstract class Bird implements Flyable{
    private double height;
    private double weight;
    private double wingSize;
    public Bird(){
        this(0.0,0.0,0.0);
    }
    public Bird(double wingSize, double weight, double height){
        this.height = height;
        this.weight = weight;
        this.wingSize = wingSize;
    }
    public double getHeight(){
        return this.height;
    }
    public double getWeight(){
        return this.weight;
    }
    public double getWingSize(){
        return this.wingSize;
    }
    public void setHeight(double height){
        this.height = height;
    }
    public void setWeight(double weight){
        this.weight = weight;
    }
    public void setWingSize(double wingSize){
        this.wingSize = wingSize;
    }
    public void eat(double food){
        if(food>0){
            this.weight += food;
        }else{
            System.out.println("Input cannot be negative number.");
        }
    }
}
