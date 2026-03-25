/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
public abstract class Spell {
    private final String name;
    private int damage;
    public Spell(String name){
        this.name = name;
        this.damage = 0;
    }
    public Spell(){
        this.name = "";
        this.damage = 0;
    }
    public String getName(){
        return this.name;
    }
    public int getDamage(){
        return this.damage;
    }
    public void setDamge(int damage){
        this.damage = damage;
    }
}
