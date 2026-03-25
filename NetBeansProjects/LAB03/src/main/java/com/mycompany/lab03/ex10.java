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
public class ex10 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int odd = 0;
        int even = 0;
        while (true){
            int num = sc.nextInt();
            if(num == -1){
                System.out.print("Odd number = ");
                System.out.print(odd);
                System.out.print(" and ");
                System.out.print("Even number = ");
                System.out.print(even);
                break;
            }
            if (num % 2 == 0){
                even += 1;
            }else{
                odd += 1;
            }
            
        }
    }
}
