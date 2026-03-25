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
public class Poring implements MouseListener {
    
    //STEP 0 : Attribute
    static int count = 0;
    JFrame fr;
    JPanel pMain;
    JLabel lcount;
    JLabel img;
    ImageIcon icon;
    
    public Poring(){
        count += 1;
        
        //STEP 1 : Create
        fr = new JFrame();
        pMain = new JPanel();
        lcount = new JLabel(String.valueOf(this.count), SwingConstants.CENTER);
        icon = new ImageIcon("src/images.jpeg");
        img = new JLabel(icon); //senitize img to JLabel
        
        // STEP2: Config
        pMain.setLayout(new BorderLayout());
        
        // STEP3: Add
        pMain.add(img,BorderLayout.CENTER);
        pMain.add(lcount,BorderLayout.SOUTH);
        fr.add(pMain);
        
        // STEP3.1: add action
        img.addMouseListener(this);
        
        // STEP4: Lastconfig
        fr.setResizable(false);
        fr.pack();
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        
        
        
    }
    
    
    //Event handler
    @Override
    public void mouseClicked(MouseEvent me){
        System.out.println("Mouse Clicked closd poring : "+ lcount.getText());
        fr.dispose();
        this.count -= 1;
    }
    public void mousePressed(MouseEvent me){}
    public void mouseReleased(MouseEvent me){}
    public void mouseEntered(MouseEvent me){}
    public void mouseExited(MouseEvent me){}
}
