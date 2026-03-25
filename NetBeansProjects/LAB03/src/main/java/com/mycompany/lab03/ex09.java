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
public class ex09 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String password = "PASS2025";
        while (true){
            System.out.print("Enter your password: ");
            String inp_password = sc.nextLine();
            if (password.equals(inp_password)) {
                System.out.println("Acess granted");
                break;
            }
            System.out.println("Try again");
        }
    }
}
