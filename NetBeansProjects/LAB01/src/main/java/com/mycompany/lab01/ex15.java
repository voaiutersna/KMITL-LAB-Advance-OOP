/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab01;

/**
 *
 * @author puttipong
 */
import java.util.*;
public class ex15 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double TotalPrice;
        int Stamp;
        TotalPrice = sc.nextDouble();
        Stamp = (int)(Math.floor(TotalPrice/50));
        System.out.println("Total Price"+TotalPrice);
        System.out.print("you got ");
        System.out.print(Stamp);
        System.out.print(" (s)");
        
        
    }
}
