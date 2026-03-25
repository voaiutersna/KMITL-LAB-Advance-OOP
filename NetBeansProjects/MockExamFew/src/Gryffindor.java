/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
public class Gryffindor extends Houses implements Magicable {
    public Gryffindor(){
        super.setName("Gryffindor");
        super.setColor("RED");
    }
    @Override
    public void attackSpell(Player player, Player target,Spell spell){
        if(spell instanceof Incendio){
//            System.out.println("GET IN attack incendio");
//            System.out.println("HP"+target.getHP());
//            System.out.println(player.getAttackDamage()+spell.getDamage());
//            System.out.println("--------------");
            target.setHP(target.getHP() - ( spell.getDamage() + player.getAttackDamage()));
            player.setMana(player.getMana()-4);
            System.out.println("["+player.getName()+"]: use spell ("+"Incendio"+")!");
        }
        if(spell instanceof Expelliarmus){
//            System.out.println("GET IN attack Expelliarmus");
//            System.out.println(spell.getDamage());
//            System.out.println("HP"+target.getHP());
//            System.out.println(player.getAttackDamage()+spell.getDamage());
//            System.out.println("--------------");
            target.setHP(target.getHP() - (spell.getDamage() + player.getAttackDamage()));
            player.setMana(player.getMana()-3);
            System.out.println("["+player.getName()+"]: use spell ("+"Expelliarmus"+")!");
        }
        
    }
    @Override
     public void defense(Player player,Player damager){
         player.setMana(player.getMana()+4);
         player.setHP(player.getHP()+3);
         System.out.println(player.getName()+": Episkey !");
     }
}
