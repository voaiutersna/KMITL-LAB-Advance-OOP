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
public class ex17 {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your excersise time: ");
        double time1 = sc.nextDouble();
        System.out.print("Enter your excersise time: ");
        double time2 = sc.nextDouble();
        double time = time1 + time2;
        int hour,min,sec;
        double curr;
        hour = (int)(time/(60*60));
        curr = time%(60*60);
        min = (int)(curr/60);
        sec = (int)(curr%60);
        System.out.print("It is ");
        System.out.print(hour);
        System.out.print(" hours ");
        System.out.print(min);
        System.out.print(" minutes");
        System.out.print(" and ");
        System.out.print(sec);
        System.out.print(" seconds.");
        
    }
}
