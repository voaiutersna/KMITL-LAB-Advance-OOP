/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab03;

/**
 *
 * @author puttipong
 */
import java.util.*;
public class ex14 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String text = "";
        String result02 = "";
        while (true){
            System.out.print("Enter a character: ");
            String character = sc.next();
            if (character.equals("z")){
                break;
            }
            if (character.length() != 1){
                System.out.println("Invalid input. Only lowercase a-z are allowed.");
                continue;
            }
            
            char c = character.charAt(0);
            if (c >= 'a' && c < 'z'){
                text += c;
                if (c != 'a' && c != 'e'&& c != 'i'&& c != 'o'&& c != 'u'){
                    result02 += c;
                }
            }else{
                System.out.println("Invalid input. Only lowercase a-z are allowed. ");
            }
        }
        System.out.println("All characters enterd: "+text);
        System.out.println("Consonants only: " + result02);
        
    }
}
