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
public class PoringConstructor implements ActionListener {
    //STEP0 : Attribute
    JFrame fr;
    JPanel p;
    JButton btn;
    
    public PoringConstructor(){
        //STEP1 : Create
        fr = new JFrame();
        p = new JPanel();
        btn = new JButton("Poring");
        //STEP2 : Config
        p.setLayout(new FlowLayout());
        
        //STEP3 : Add
        p.add(btn);
        fr.add(p);
        
        //STEP3.1 : Add Event
        btn.addActionListener(this);
        
        //STEP4 : Last config
        fr.setSize(100,50);
        fr.setLocation(300, 300);
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
    }
    
    public void actionPerformed(ActionEvent ae){
        Poring por = new Poring();
    }

    
    
}
