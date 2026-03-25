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
public class LogGUI implements  ActionListener, WindowListener {
    //Attribute
    JFrame fr;
    JPanel pmain,pbutton;
    static JTextArea area;
    static JLabel ldate,ltime, llogs;
    JButton bclear;
    static int count;
    
    public LogGUI(){
        
        //Create 
        fr = new JFrame("Log Window");
        area = new JTextArea();
        pmain = new JPanel();
        pbutton = new JPanel();
        llogs = new JLabel("Total Logs: 0");
        bclear = new JButton("Clear Logs");
        
        //Config
        area.setEditable(false);
        llogs.setPreferredSize(new Dimension(300, 30));
        pmain.setLayout(new BorderLayout());
        pbutton.setLayout(new FlowLayout());
        
        //add
        pbutton.add(llogs);
        pbutton.add(bclear);
        
        pmain.add(area,BorderLayout.CENTER);
        pmain.add(pbutton,BorderLayout.SOUTH);
        fr.add(pmain);
        
        //add event
        bclear.addActionListener(this);
        fr.addWindowListener(this);
        
        fr.setSize(450, 300);
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    }
    
    public static void AddText(String message){
        try(FileInputStream f = new FileInputStream("src/logs.txt")){
            int i = f.read();
            String loadedtext = "";
            while (i != -1){
                loadedtext += (char)i;
                i = f.read();
            }
            
            area.append(loadedtext);
            llogs.setText("Total Logs: "+String.valueOf(count));
        }catch(IOException err){
            System.out.println("Error from loading file");
        }
        
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        String date = now.format(dateFormatter);
        String time = now.format(timeFormatter);
        
        String addmessage = date+" " + time +": "+message;
        
        String oldtext = area.getText();
        area.setText(oldtext+"\n"+addmessage);
        count += 1;
        
        llogs.setText("Total Logs: "+String.valueOf(count));
    }
    
    
    

    
    @Override
    public void actionPerformed(ActionEvent ae){
        Object source = ae.getSource();
        if (source == bclear){
            System.out.println("Clearing");
            area.setText("");
            count = 0;
            llogs.setText("Total Logs: "+String.valueOf(count));
            
        }
    }
    @Override
    public void windowOpened(WindowEvent we){
        
    }
    @Override
    public void windowClosing(WindowEvent we){
        System.out.println("Closing");
        ClockGUI.isopened = false;
        
        try(FileOutputStream f = new FileOutputStream("src/logs.txt")){
            
            String savingtext = area.getText();
            for(int i = 0;i<savingtext.length();i++){
                f.write(savingtext.charAt(i));
            }
            System.out.println("Finished saving");
            
        }catch(IOException err){
            System.out.println("error");
        }
        
        fr.dispose();
    }
    @Override
    public void windowClosed(WindowEvent we){}
    @Override
    public void windowIconified(WindowEvent we){}
    @Override
    public void windowDeiconified(WindowEvent we){}
    @Override
    public void windowActivated(WindowEvent we){}
    @Override
    public void windowDeactivated(WindowEvent we){}
    
    }
}
