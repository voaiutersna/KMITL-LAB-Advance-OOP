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
import java.io.*;

public class StudentView implements ActionListener, WindowListener {
    //STEP 0 : Attribute
    JFrame fr;
    JPanel pMain, pInfo, pButton;
    JLabel lId, lName, lMoney, money;
    JTextField id, name;
    JButton bDeposit, bWithDraw;
    
    public StudentView(){
        //STEP 1 : Create
        fr = new JFrame();
        pMain = new JPanel();
        pInfo = new JPanel();
        pButton = new JPanel();
        lId = new JLabel(" ID:");
        lName = new JLabel(" NAME:");
        lMoney = new JLabel(" Money:");
        money = new JLabel("0");
        id = new JTextField();
        name = new JTextField();
        bDeposit = new JButton("Deposit");
        bWithDraw = new JButton("WithDraw");
        
        //STEP 2 : Config
        pMain.setLayout(new BorderLayout());
        pInfo.setLayout(new GridLayout(3,2));
        pButton.setLayout(new FlowLayout());
        
        //STEP 3 : Add
        pInfo.add(lId);
        pInfo.add(id);
        pInfo.add(lName);
        pInfo.add(name);
        pInfo.add(lMoney);
        pInfo.add(money);
        pButton.add(bDeposit);
        pButton.add(bWithDraw);
        pMain.add(pInfo, BorderLayout.CENTER);
        pMain.add(pButton, BorderLayout.SOUTH);
        fr.add(pMain);
        
        //STEP 3.1 : Add Event
        bDeposit.addActionListener(this);
        bWithDraw.addActionListener(this);
        fr.addWindowListener(this);
        
        //STEP 4 : Last config
        fr.pack();
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
    }
    @Override
    public void actionPerformed(ActionEvent ae){
        Object source = ae.getSource();
        String text = ae.getActionCommand();
        if (source == bDeposit){
            money.setText(String.valueOf(Integer.parseInt(money.getText())+100));
//            System.out.println(text);
        }

        if (source == bWithDraw){
            money.setText(String.valueOf(Integer.parseInt(money.getText())-100));
//            System.out.println(text);
        }
    }
    
    //File loading Handler
    @Override
    public void windowOpened(WindowEvent we){
        System.out.println("Loading data");
        try (FileInputStream fOut = new FileInputStream("src/StudentM.dat");ObjectInputStream in = new ObjectInputStream(fOut)){
            Student s = (Student) in.readObject();
            id.setText(String.valueOf(s.getId()));
            name.setText(String.valueOf(s.getName()));
            money.setText(String.valueOf(s.getMoney()));
        }catch(IOException err){
            System.out.println("Error captured");
        }catch(ClassNotFoundException err){
            System.out.println("Class not found");
        }
        
    //File Saving Handler
    }
    @Override
    public void windowClosing(WindowEvent we){
        System.out.println("Saving data");
        Student person = new Student(name.getText(), Integer.parseInt(id.getText()),Integer.parseInt(money.getText()));
        
        //Write Process
        try (FileOutputStream fOut = new FileOutputStream("src/StudentM.dat");ObjectOutputStream oout = new ObjectOutputStream(fOut)){
            oout.writeObject(person);
        }catch( IOException err){
            System.out.println("Error captured");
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
