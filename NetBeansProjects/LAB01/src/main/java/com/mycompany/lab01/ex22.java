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
public class ex22 {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        double price = sc.nextDouble();
        double vat = (7.0/100.0)*price;
        double result = price+vat;
        System.out.print(result);
    }
}
