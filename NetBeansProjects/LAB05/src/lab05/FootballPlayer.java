/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab05;

/**
 *
 * @author puttipong
 */
public class FootballPlayer extends Player {
    private int playerNumber;
    private String position;
    //method
    public void setPlayerNumber(int n){
        this.playerNumber = n;
    }
    public void setPosition(String p){
        this.position = p;
    }
    public int getPlayerNumber(){
        return this.playerNumber;
    }
    public String getPosition(){
        return this.position;
    }
    public boolean isSamePosition(FootballPlayer p){
        boolean valid_postion = this.position.equals(p.position);
        return (valid_postion && super.isSameTeam(p));
    }
}
