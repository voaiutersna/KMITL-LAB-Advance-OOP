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
public class ex16 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int max = 0;
        int min = 0;
        boolean first = true;
        while (true){
            System.out.print("Enter a number (-1 to stop): ");
            int number = sc.nextInt();
            if (first){
                if (number == -1){
                    System.out.print("No numbers were entered.");
                    break;
                }
                max = number;
                min = number;
                first = false;
                continue;
            }
            if (number == -1){
                System.out.println("Maximum = "+ String.valueOf(max));
                System.out.println("Minimum = " + String.valueOf(min));
                break;
            }
            if (number > max){
                max = number;
            }
            if (number < min){
                min = number;
            }
            
        }
        
    }
}
