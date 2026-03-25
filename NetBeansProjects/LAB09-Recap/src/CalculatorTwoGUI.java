/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CalculatorTwoGUI implements ActionListener {
        //Attribute
        private JFrame fr;
        private JPanel p,pButton;
        private JTextField txt;
        private JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b0,bc,bEqual,bPlus,bMinus,bMultiply,bDevide;
        private String num1, num2, operator;
    public CalculatorTwoGUI(){
        fr = new JFrame();
        p = new JPanel();
        pButton = new JPanel();
        txt = new JTextField();
        num1 = "";
        num2 = "";
        operator = "";
        //button
        b1 = new JButton("1");
        b2 = new JButton("2");
        b3 = new JButton("3");
        b4 = new JButton("4");
        b5 = new JButton("5");
        b6 = new JButton("6");
        b7 = new JButton("7");
        b8 = new JButton("8");
        b9 = new JButton("9");
        b0 = new JButton("0");
        bc = new JButton("c");
        bEqual = new JButton("=");
        bPlus = new JButton("+");
        bMinus = new JButton("-");
        bMultiply = new JButton("*");
        bDevide = new JButton("/");
        
        pButton.setLayout(new GridLayout(4,4));
        pButton.add(b7);
        pButton.add(b8);
        pButton.add(b9);
        pButton.add(bPlus);
        pButton.add(b4);
        pButton.add(b5);
        pButton.add(b6);
        pButton.add(bMinus);
        pButton.add(b1);
        pButton.add(b2);
        pButton.add(b3);
        pButton.add(bMultiply);
        pButton.add(b0);
        pButton.add(bc);
        pButton.add(bEqual);
        pButton.add(bDevide);
        
        p.setLayout(new BorderLayout());
        p.add(txt,BorderLayout.NORTH);
        p.add(pButton,BorderLayout.CENTER);
        
        //Add action
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
        b0.addActionListener(this);
        bc.addActionListener(this);
        bEqual.addActionListener(this);
        bPlus.addActionListener(this);
        bMinus.addActionListener(this);
        bMultiply.addActionListener(this);
        bDevide.addActionListener(this);
        txt.addActionListener(this);
        
        
        fr.add(p);
        fr.setSize(300,300);
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae){
        Object source = ae.getSource();
        String button_text = ae.getActionCommand();
        
        if (source == bc){
            //clear
            txt.setText("");
            num1 = "";
            num2 = "";
            operator = "";
        }
        else if(source == bPlus || source == bMinus || source == bDevide || source == bMultiply){
            if (txt.getText().isEmpty()){
                System.out.println("Please enter the number first");
            }else{
                num1 = txt.getText();
                operator = button_text;
                txt.setText("");
            }
//            System.out.println(num1);
//            System.out.println(operator);
        }
        else if(source == bEqual){
            if (num1.isEmpty() || operator.isEmpty() || txt.getText().isEmpty()){
                System.out.println("Missing Number or Operator");
            }
            else{
                double result = 0;
                num2 = txt.getText();
                if (operator.equals("+")){
                    result = Double.parseDouble(num1) + Double.parseDouble(num2);
                    txt.setText(String.valueOf(result));
                    num1 = "";
                    num2 = "";
                    operator = "";
                }
                else if (operator.equals("-")){
                    result = Double.parseDouble(num1) - Double.parseDouble(num2);
                    txt.setText(String.valueOf(result));
                    num1 = "";
                    num2 = "";
                    operator = "";
                }
                else if (operator.equals("*")){
                    result = Double.parseDouble(num1) * Double.parseDouble(num2);
                    txt.setText(String.valueOf(result));
                    num1 = "";
                    num2 = "";
                    operator = "";
                }
                else if (operator.equals("/")){
                    result = Double.parseDouble(num1) / Double.parseDouble(num2);
                    txt.setText(String.valueOf(result));
                    num1 = "";
                    num2 = "";
                    operator = "";
                }
                
            }
        }
        else{
            //number
            txt.setText(txt.getText()+button_text);
        }
//        System.out.println(command);
//        //Debug
//        System.out.println(source);
//        if(source == b1){
//            System.out.println("You clicked button 1");
//        }
//        if(source == bc){
//            System.out.println("You clicked button c");
//        }
//        if (source == b1){
//            num1 = b1.getText();
//            num1 = b1.getActionCommand();
//            System.out.println(num1);
//        }
    }
}
