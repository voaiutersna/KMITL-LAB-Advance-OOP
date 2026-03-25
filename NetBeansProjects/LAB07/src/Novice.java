/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
public class Novice extends Player{
    public Novice(){
        super.setHP(10);
        super.setMP(10);
        super.setATK(5);
    }
    public void addEquipment(Item i){
        i.use(this);
    }
    @Override
    public void attack(Player p){
        p.attacked(this.getATK());
    }
    @Override
    public void attacked(double n){
        super.setHP(super.getHP()-n);
    }
}
