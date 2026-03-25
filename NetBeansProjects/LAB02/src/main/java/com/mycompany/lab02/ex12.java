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
public class ex12 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int age = sc.nextInt();
        int numDay1 = sc.nextInt();
        int numDay2 = sc.nextInt();
        double weight = sc.nextDouble();
        double salary = 0;
        
        if (age >= 21 && age <=30) {
            salary = (numDay1 * 300) - (numDay2 * 50);
        }else if(age >= 31 && age <=40){
            salary = (numDay1 * 500) - (numDay2 * 50);
        }else if(age >= 41 && age <=50){
            salary = (numDay1 * 1000) - (numDay2 * 25);
        }else if(age >= 51 && age <=60){
            salary = (numDay1 * 3000);
        }
        
        //bonus
        double bonus = 0;
        if(weight >=10 && weight <=60){
            bonus = salary + 5000;
        }else if(weight >=61 && weight <=90){
            bonus = salary + (5000-((weight-60)*10));
        }
        System.out.println("Hi, "+name);
        System.out.print("Your salary is ");
        System.out.print(salary);
        System.out.println(" Bath ");
        System.out.print("Your Bonus is ");
        System.out.print(bonus);
        System.out.println(" Bath ");
    }
}
