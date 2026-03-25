/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab05;

/**
 *
 * @author puttipong
 */
public class Player {
    //Attribute
    private String name;
    private String team;
    //Mehtod
    public String getName(){
        return this.name;
    }
    public void setName(String n){
        this.name = n;
    }
    public String getTeam(){
        return this.team;
    }
    public void setTeam(String t){
        this.team = t;
    }
    public boolean isSameTeam(Player p){
        return this.team.equals(p.team);
    }
}
