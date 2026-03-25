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
import java.time.*;
import java.time.format.*;
import java.io.*;
public class ChatDemo implements ActionListener, WindowListener {
    //STEP0 : Attribute
    JFrame fr;
    JPanel pMain, pButton;
    JTextArea area;
    JTextField txt;
    JButton bSubmit, bReset;
    
    public ChatDemo(){
        //STEP1 : Create
        fr = new JFrame();
        pMain = new JPanel();
        pButton = new JPanel();
        area = new JTextArea(20,45);
        txt = new JTextField(45);
        bSubmit = new JButton("Submit");
        bReset = new JButton("Reset");
        
        //STEP2 : Config
        pMain.setLayout(new BorderLayout());
        pButton.setLayout(new FlowLayout());
        
        //STEP3 : Add
        pButton.add(bSubmit);
        pButton.add(bReset);
        pMain.add(area, BorderLayout.NORTH);
        pMain.add(txt, BorderLayout.CENTER);
        pMain.add(pButton, BorderLayout.SOUTH);
        fr.add(pMain);
        fr.pack();
        
        //Add action
        bSubmit.addActionListener(this);
        bReset.addActionListener(this);
        
        fr.addWindowListener(this);
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        

    }
    
    
    @Override
    public void actionPerformed(ActionEvent ae){
        Object source = ae.getSource();
        String text = ae.getActionCommand();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        String time = dtf.format(LocalDateTime.now());
        if (source == bSubmit){
            String msg = txt.getText();
            String log = time + " : " + msg + "\n";
            area.append(log);
            txt.setText("");
//            System.out.println(text);
        }

        if (source == bReset){
            area.setText("");
//            System.out.println(text);
        }
        
        
    }
    
    //Loading File handler
    @Override
    public void windowOpened(WindowEvent we){
        try(FileInputStream f = new FileInputStream("src/ChatDemo.dat")){
            int i = f.read();
            String loadedTxt = "";
            while (i != -1){
                loadedTxt += (char)i;
                i = f.read();
            }
            area.append(loadedTxt);
            System.out.println("Loaded text");
        }catch(IOException err){
            System.out.println("Error Captured");
        }
//        System.out.println("OPEN");
    }
    //Saving File handler
    @Override
    public void windowClosing(WindowEvent we){
        try(FileOutputStream f = new FileOutputStream("src/ChatDemo.dat")){
            String savingTxt = area.getText();
            for (int i = 0;i<savingTxt.length();i++){
                f.write(savingTxt.charAt(i));
            }
            System.out.println("Saving Done");
        }catch(IOException err){
            System.out.println("Error Captured");
        }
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