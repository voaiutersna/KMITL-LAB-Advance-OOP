/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
import java.awt.*;
import javax.swing.*;

public class CalculatorTwoGUI {
        //Attribute
        private JFrame fr;
        private JPanel p,pButton;
        private JTextField txt;
        private JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b0,bc,bEqual,bPlus,bMinus,bMultiply,bDevide;
        
    public CalculatorTwoGUI(){
        JFrame fr = new JFrame();
        JPanel p = new JPanel();
        JPanel pButton = new JPanel();
        JTextField txt = new JTextField();
        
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
        
        fr.add(p);
        fr.setSize(300,300);
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
