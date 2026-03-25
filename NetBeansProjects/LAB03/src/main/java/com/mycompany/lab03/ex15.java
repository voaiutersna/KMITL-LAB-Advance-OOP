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
public class ex15 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        double total = 0;
        int count = 0;
        while (total <= 1000){
            System.out.print("Enter deposit amount: ");
            double num = sc.nextDouble();
            count += 1;
            total += num;
        }
        System.out.println("Target reached!!!");
        System.out.println("Total amount saved = "+ String.valueOf(total));
        System.out.println("Number of deposits = "+ String.valueOf(count));
    }
}
