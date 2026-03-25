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
public class ex11 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Input your money: ");
        double money = sc.nextDouble();
        System.out.print("Input your account type(Please type A B C or X in uppercase) : ");
        String account = sc.next();
        double total_money = 0;
        double vat = 0;
        if (account.equals("A")){
            vat = (1.5/100.0) * money;
            total_money = vat + money;
        }else if(account.equals("B")){
            vat = (2.0/100.0) * money;
            total_money = vat + money;
        }else if(account.equals("C")){
            vat = (1.5/100.0) * money;
            total_money = vat + money;
        }else if(account.equals("X")){
            vat = (5.0/100.0) * money;
            total_money = vat + money;
        }
        System.out.print("Your total money in one year : ");
        System.out.print(total_money);
    }
}
