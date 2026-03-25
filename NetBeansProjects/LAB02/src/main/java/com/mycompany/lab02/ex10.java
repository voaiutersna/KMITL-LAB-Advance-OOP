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
public class ex10 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        double salary = sc.nextDouble();
        double vat = 0;
        if (salary > 50000.0){
            vat = (10.0/100.0) * salary; 
        }else if(salary<= 50000.0){
            vat = (5.0/100.0) * salary;
        }
        System.out.print(vat);
    }
}
