/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;


public class TextEditor implements ActionListener {
    //Attribute
    JFrame fr;
    JPanel pMain;
    JMenuBar mb;
    JMenu mfile;
    JMenuItem mnew,mopen,msave,mclose;
    JTextArea area;
    public TextEditor(){
        
        //Create
        fr = new JFrame();
        mb = new JMenuBar();
        mfile = new JMenu("File");
        mnew = new JMenuItem("New");
        mopen = new JMenuItem("Open");
        msave = new JMenuItem("Save");
        mclose = new JMenuItem("Close");
        pMain = new JPanel();
        area = new JTextArea();
        //config
        pMain.setLayout(new BorderLayout());
        
        //Add
        mfile.add(mnew);
        mfile.add(mopen);
        mfile.add(msave);
        mfile.addSeparator();
        mfile.add(mclose);
        mb.add(mfile);
        pMain.add(area,BorderLayout.CENTER);
        fr.add(pMain);
        //fr.add(mb); not add like this
        fr.setJMenuBar(mb);
        
        //add event
        mnew.addActionListener(this);
        mopen.addActionListener(this);
        msave.addActionListener(this);
        mclose.addActionListener(this);
        
        
        fr.setSize(400, 200);
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    //handler event
    @Override
    public void actionPerformed(ActionEvent ae){
        Object source = ae.getSource();
        String name = ae.getActionCommand();
        
        if(source == mnew){
            area.setText("");
        }
        if(source == mopen){
            JFileChooser fc = new JFileChooser();
            fc.showOpenDialog(fr); // fr คือ ตัวแปรออปเจ็ค JFrame
            File f = fc.getSelectedFile();
            try(FileInputStream fin = new FileInputStream(f)){
                int i = fin.read();
                String text = "";
                while(i != -1){
                    text += (char)i;
                    i = fin.read();
                }
                area.setText(text);
            }catch(IOException er){
                System.out.println("GOT ERROR FROM FILE (Maybe Open .dat file or binary file");
            }
            
            
        }
        if(source == msave){
            JFileChooser fc = new JFileChooser();
            fc.showSaveDialog(fr); // fr คือ ตัวแปรออปเจ็ค JFrame
            File f = fc.getSelectedFile();
            try(FileOutputStream fin = new FileOutputStream(f)){
                String savingTxt = area.getText();
                for (int i = 0;i<savingTxt.length();i++){
                    fin.write(savingTxt.charAt(i));
                }
            }catch(IOException err){
                System.out.println("Error from saving file");
            }
        }
        if(source == mclose){
            System.exit(0);
        }
    }
}
