/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
public class ExceptionDemo {
    public static void main(String[] args) {
        try{
            double a = Double.parseDouble(args[0]);
            double b = Double.parseDouble(args[1]);
            double c = Double.parseDouble(args[2]);
            if (a == 0.0){
                throw new ArithmeticException("a cant be zero");
            }
            double x = (-b + Math.sqrt((b*b) - (4*a*c)))/(2*a);
            double y = (-b - Math.sqrt((b*b) - (4*a*c)))/(2*a);
            System.out.println("x1:"+x);
            System.out.println("x2:"+y);
        }catch(ArithmeticException er){
            System.out.println("Cant devide by zero");
        }catch(NumberFormatException er){
            System.out.println("Acceptable only number");
        }catch(ArrayIndexOutOfBoundsException er){
            System.out.println("Please enter 3 number as a, b, and c respectively");
        }

    }
}
