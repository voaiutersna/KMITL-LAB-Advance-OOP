/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab02;

/**
 *
 * @author puttipong
 */
import java.util.*;
public class ex13 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter GPA:");
        double GPA = sc.nextDouble();
        System.out.print("Enter family income:");
        double salary = sc.nextDouble();
       
        
        if (GPA >= 3.5) {
            if (salary <= 15000){
                System.out.println("You are eligible for a scholarship.");        
            }else{
                System.out.println("You are not eligible for a scholarship.");
            }
        }else{
            System.out.println("You are not eligible for a scholarship.");
        }
    }
}
