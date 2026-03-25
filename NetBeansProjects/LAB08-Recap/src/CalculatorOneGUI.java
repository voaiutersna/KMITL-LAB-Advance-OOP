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
public class CalculatorOneGUI {
    // Attribute
    private JFrame fr;
    private JPanel p,space1,space2;
    private final JButton btnPlus, btnMinus, btnMultiply, btnDevide;
    private JTextField txt1,txt2,txt3;
    
    public CalculatorOneGUI(){
        //button
        btnPlus = new JButton("PLUS");
        btnMinus = new JButton("MINUS");
        btnMultiply = new JButton("MULTIPLY");
        btnDevide = new JButton("DEVIDE");
        //textField
        txt1 = new JTextField();
        txt2 = new JTextField();
        txt3 = new JTextField();
        
        fr = new JFrame("CalculatorOneGUI");
        p = new JPanel();
        space1 = new JPanel();
        space2 = new JPanel();
        
        //component button
        p.setLayout(new FlowLayout());
        p.add(btnPlus);
        p.add(btnMinus);
        p.add(btnMultiply);
        p.add(btnDevide);
        
        
        //add compo to frame
        fr.setLayout(new GridLayout(4,1));
        fr.add(txt1);
        fr.add(txt2);
        fr.add(p);
        fr.add(txt3);
        
        
        fr.pack();
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
