/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
public class Player {
    private String name;
    private int attackDamage = 2;
    private Houses house;
    private int hp = 20;
    private int mana = 50;
    
    public Player(){
        this.name = "";
        this.house = null;
    }
    public Player(String name){
        this.name = name;
        this.house = null;
    }
    public Player(String name, int hp){
        this.name = name;
        this.house = null;
        this.hp = hp;
    }
    public String getName(){
        return this.name;
    }
    public int getHP(){
        return this.hp;
    }
    public void setHP(int hp){
        if (hp < 0){
            this.hp = 0;
            return;
        }
        if(hp>20){
            this.hp = 20;
        }
        this.hp = hp;
    }
    public int getAttackDamage(){
        return this.attackDamage;
    }
    public int getMana(){
        return this.mana;
    }
    public void setMana(int mana){
        this.mana = mana;
    }
    public Houses getHouses(){
        return this.house;
    }
    public void setHouses(Houses houses){
        this.house = houses;
    }
    @Override
    public String toString(){
        return "[Player] : "+this.name+" HP: "+this.hp+" Mana: "+this.mana+" || "+this.house;
    }
    public void attack(Player target,Spell spell){
//        System.out.println("GET IN "+this.house.getName());
        if (this.house.getName().equals("Gryffindor")){
            System.out.println("SKIBIDI");
            Gryffindor g = (Gryffindor) this.house;
            g.attackSpell(this, target, spell);
        }
        if (this.house.getName().equals("Hufflepuff")){
            Hufflepuff g = (Hufflepuff) this.house;
            g.attackSpell(this, target, spell);
        }
        if(target.getHP() <= 0){
            System.out.println("[DEAD]: "+target.getName()+" was killed by "+this.getName());
        }
    }
    public void protectFromPlayer(Player target){
        if (this.house.getName().equals("Gryffindor")){
            Gryffindor g = (Gryffindor) this.house;
            g.defense(this, target);
        }
        if (this.house.getName().equals("Hufflepuff")){
            Hufflepuff g = (Hufflepuff) this.house;
            g.defense(this, target);
        }
    }
    
}
