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
public class ex15 {
    public static void main(String[] args) {
        int x;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        x = sc.nextInt();
        switch (x) {
            case 1: case 2:
                System.out.print("Green");
                break;
            case 3: case 4: case 5:
                System.out.print("Blue");
                break;
            default:
                System.out.print("number 1-5 only");
        }
        System.out.print("red");
    }
}
