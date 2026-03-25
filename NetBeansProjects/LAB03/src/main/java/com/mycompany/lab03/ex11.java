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
public class ex11 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of item: ");
        
        double total_price = 0;
        int loop = sc.nextInt();
        for (int i =1;i<loop+1;i++) {
            System.out.print("Enter price for item ");
            System.out.print(i);
            System.out.print(": ");
            double price = sc.nextDouble();
            total_price += price;
        }
        System.out.print("Total = ");
        System.out.println(total_price);
        
        System.out.print("Enter amount paid: ");
        double paid = sc.nextDouble();
        double change = Math.abs(total_price - paid);
        System.out.print("Change = ");
        System.out.print(change);
        
        
    }
}
