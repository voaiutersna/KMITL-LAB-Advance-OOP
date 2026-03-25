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
public class ex17 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Please insert a number : ");
        int loop = sc.nextInt();
        for (int i = 1;i<loop+1;i++){
            if (i % 5 == 0){
                System.out.print('\'');
            }else{
                System.out.print('|');
            }
            
        }
        
    }
}
