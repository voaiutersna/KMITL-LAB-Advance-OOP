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
public class ex23 {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Hour: ");
        int hour = sc.nextInt();
        System.out.print("Mins: ");
        int min = sc.nextInt();
        int sec = hour*60*60;
        sec += min * 60;
        System.out.print("Secs = ");
        System.out.print(sec);
    }
}
