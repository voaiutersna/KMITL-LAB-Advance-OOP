/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */

class Student{
    public String name;
    public double mScore;
    public double fScore;
    public void showGrade(){
        double s = (this.mScore * 0.4) + (this.fScore) + 20;
        if (80 <= s){
            System.out.println("Your grade is A.");
        }else if(70<=s && s<80){
            System.out.println("Your grade is B.");
        }else if(60<=s && s<70){
            System.out.println("Your grade is C.");
        }else if(50<=s && s<60){
            System.out.println("Your grade is D.");
        }else{
            System.out.println("Your gradei s F.");
        }
    }
}

public class ex03 {
    public static void main(String[] args) {
        Student s = new Student();
        s.mScore = 80;
        s.fScore = 80;
        s.showGrade();
    }
}
