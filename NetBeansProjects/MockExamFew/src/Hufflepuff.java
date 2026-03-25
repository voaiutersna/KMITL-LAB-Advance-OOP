/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
public class Hufflepuff extends Houses implements Magicable{
    public Hufflepuff(){
        super.setName("Hufflepuff");
        super.setColor("YRLLOW");
    }
    @Override
    public void attackSpell(Player player, Player target,Spell spell){
        if(spell instanceof Incendio){
            target.setHP(target.getHP() - (spell.getDamage() + player.getAttackDamage()));
            player.setMana(player.getMana()-3);
            System.out.println("["+player.getName()+"]: use spell ("+"Incendio"+")!");
        }
        if(spell instanceof Expelliarmus){
            target.setHP(target.getHP() - (spell.getDamage() + player.getAttackDamage()));
            player.setMana(player.getMana()-4);
            System.out.println("["+player.getName()+"]: use spell ("+"Expelliarmus"+")!");
        }
        
    }
    @Override
     public void defense(Player player,Player damager){
         player.setMana(player.getMana()+3);
         player.setHP(player.getHP()+4);
         System.out.println(player.getName()+": Protego !");
     }
}
