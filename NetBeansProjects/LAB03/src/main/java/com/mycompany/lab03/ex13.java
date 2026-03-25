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
public class ex13 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int student = sc.nextInt();
        String result = "";
        int Excellent = 0 , Good = 0, Fair = 0,Poor = 0;
        for (int i =1;i<student+1;i++) {
            System.out.print("Enter score for student ");
            System.out.print(i);
            System.out.print(": ");
            int num = sc.nextInt();
            if (num >= 80){
                System.out.println("Excellent");
                Excellent += 1;
            }else if(num>= 60 && num <= 79){
                System.out.println("Good");
                Good += 1;
            }else if(num>= 50 && num <= 59){
                System.out.println("Fair");
                Fair += 1;
            }else if(num>= 0 && num < 50){
                System.out.println("Poor");
                Poor += 1;
            }
    }
        System.out.println("Summary: ");
        System.out.println("Excellent: " + String.valueOf(Excellent));
        System.out.println("Good: " + String.valueOf(Good));
        System.out.println("Fair: " + String.valueOf(Fair));
        System.out.println("Poor: " + String.valueOf(Poor));
    }
}
