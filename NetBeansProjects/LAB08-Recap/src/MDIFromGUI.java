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
public class MDIFromGUI extends JFrame {
    //STEP0:Attribute
    private JDesktopPane desktopPane;
    private JInternalFrame frame1, frame2, frame3;
    private JMenuBar mb;
    private JMenu mFile,mEdit,mView,mHelp,mNew;
    private JMenuItem mWindow,mMessage,mOpen,mSave,mExit;
    public MDIFromGUI(){
        //STEP1:Create
        mb = new JMenuBar();
        mFile = new JMenu("File");
        mEdit = new JMenu("Edit");
        mView = new JMenu("View");
        mHelp = new JMenu("Help");
        mNew = new JMenu("New");
        mWindow = new JMenuItem("Window");
        mMessage = new JMenuItem("Message");
        mOpen = new JMenuItem("Open");
        mSave = new JMenuItem("Save");
        mExit = new JMenuItem("Exit");
        
        
        desktopPane = new JDesktopPane();
        frame1 = new JInternalFrame("Application01",true,true,true);
        frame2 = new JInternalFrame("Application02",true,true,true);
        frame3 = new JInternalFrame("Application03",true,true,true);
        
        //STEP2:Configuration
        frame1.setSize(200,120);
        frame2.setSize(200,120);
        frame3.setSize(300,200);
        
        frame1.setVisible(true);
        frame2.setVisible(true);
        frame3.setVisible(true);
        
        //STEP3:Add
        desktopPane.add(frame1);
        desktopPane.add(frame2);
        desktopPane.add(frame3);
        //Menu
        mNew.add(mWindow);
        mNew.addSeparator();
        mNew.add(mMessage);
        mFile.add(mNew);
        mFile.add(mOpen);
        mFile.addSeparator();
        mFile.add(mSave);
        mFile.add(mExit);
        mb.add(mFile);
        mb.add(mEdit);
        mb.add(mView);
        mb.add(mHelp);
        
        //Location
        frame1.setLocation(100, 300);
        frame2.setLocation(frame1.getX()/2 + frame1.getWidth() , (frame1.getY()+frame1.getHeight())- 300  );
        frame3.setLocation((frame2.getX()) + frame2.getWidth()+ 15 ,200 );
        
        //STEP4: Last Config
        desktopPane.setBackground(Color.black);
        this.setTitle("SubMenu Demo");
        this.setJMenuBar(mb);
        this.setLayout(new BorderLayout());
        this.add(desktopPane,BorderLayout.CENTER);
        this.setSize(1000,500);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
    }
}
