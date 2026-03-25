/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
import java.io.*;
import java.awt.event.*;
import java.awt.*;
import javax.swing.*;
import java.util.Calendar;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ClockGUI implements Runnable, ActionListener {
    
    //Attribute
    JFrame fr;
    JPanel pmain,pclock,pbutton;
    JLabel ldate,ltime;
    JTextField txt;
    JButton bsave;
    
    static Boolean isopened = false;
    
    public ClockGUI(){
        //First loading time
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        String date = now.format(dateFormatter);
        String time = now.format(timeFormatter);
        
        //Create 
        fr = new JFrame("Clock");
        pmain = new JPanel();
        pclock = new JPanel();
        pbutton = new JPanel();
        ldate = new JLabel(date);
        ltime = new JLabel(time);
        txt = new JTextField(30);
        bsave = new JButton("save");
        
        //Config
        ldate.setHorizontalAlignment(JLabel.CENTER);
        ldate.setFont(new Font("Arial",Font.PLAIN,20));
        ltime.setHorizontalAlignment(JLabel.CENTER);
        ltime.setFont(new Font("Arial",Font.BOLD,40));
        pmain.setLayout(new BorderLayout());
        pbutton.setLayout(new FlowLayout());
        
        //Add
        pbutton.add(txt);
        pbutton.add(bsave);
        pmain.add(ldate,BorderLayout.NORTH);
        pmain.add(ltime,BorderLayout.CENTER);
        pmain.add(pbutton,BorderLayout.SOUTH);
        fr.add(pmain);
        
        //Add event
        bsave.addActionListener(this);
        
        fr.setSize(450, 200);
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    
    
    @Override
    public void run(){
        while(true){
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            LocalDateTime now = LocalDateTime.now();
            String date = now.format(dateFormatter);
            String time = now.format(timeFormatter);
            this.ltime.setText(time);
            this.ldate.setText(date);
            
            try{
                Thread.sleep(1000);
                
            }catch(Exception err){
                System.out.println("Error capture from Thread");
            }
            
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent ae){
        Object source = ae.getSource();
        String message = txt.getText();
        if (source == bsave){
            System.out.println("Saving");
            
            if (isopened == false){
                LogGUI g = new LogGUI();
                LogGUI.AddText(message);
                isopened = true;
            }else{
                LogGUI.AddText(message);
            }
            
        }
    }
    
}
