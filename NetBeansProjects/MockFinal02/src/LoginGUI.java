/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
import java.awt.event.*;
import java.awt.*;
import java.io.*;
import javax.swing.*;

public class LoginGUI {
    
    //attribute
    JFrame fr;
    JPanel pmain, grid, plogin, ppassword,pbutton;
    JLabel llogin,lpassword,nothing,nothing1;
    JTextField login,password;
    JButton blogin;
    
    public LoginGUI(){
        //create
        fr = new JFrame();
        pmain = new JPanel();
        plogin = new JPanel();
        ppassword = new JPanel();
        pbutton = new JPanel();
        grid = new JPanel();
        llogin = new JLabel("Login                                                                    ",SwingConstants.LEFT);
        nothing = new JLabel();
        nothing1 = new JLabel();
        lpassword = new JLabel("Password                                                            ",SwingConstants.LEFT);
        login = new JTextField(12);
        password = new JTextField(12);
        blogin = new JButton("Login");
        
        //config
        blogin.setPreferredSize(new Dimension(200, 30)); 
        llogin.setHorizontalAlignment(JLabel.LEFT);
        lpassword.setHorizontalAlignment(JLabel.LEFT);
        pmain.setLayout(new BorderLayout());
        plogin.setLayout(new FlowLayout(FlowLayout.LEFT));
        ppassword.setLayout(new FlowLayout(FlowLayout.LEFT));
        pbutton.setLayout(new FlowLayout());
        grid.setLayout(new GridLayout(3,1));
        //add
        plogin.add(llogin);
        plogin.add(login);
        ppassword.add(lpassword);
        ppassword.add(password);
        pbutton.add(blogin);
        grid.add(nothing);
        grid.add(plogin);
        grid.add(ppassword);
        
        pmain.add(grid,BorderLayout.CENTER);
        pmain.add(pbutton,BorderLayout.SOUTH);
        
        fr.add(pmain);
        

        
        fr.setSize(400, 200);
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JOptionPane.showMessageDialog(null, "Done it", "Successfully", JOptionPane.PLAIN_MESSAGE);
    }
    
}
