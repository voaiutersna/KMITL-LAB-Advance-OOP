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
public class ex12 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of digit: ");
        int digit = sc.nextInt();
        String result = "";
        for (int i =1;i<digit+1;i++) {
            System.out.print("Enter digit ");
            System.out.print(i);
            System.out.print(": ");
            int num = sc.nextInt();
            result += num;
        }
        System.out.println();
        System.out.print("Final Code = ");
        System.out.println(result);
    }
}
