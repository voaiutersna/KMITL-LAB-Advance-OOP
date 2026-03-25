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

public class BookAdd implements ActionListener{
    JFrame fr;
    JPanel pmain, pgrid, pbutton;
    JComboBox cb;
    JTextField name,price;
    JLabel lname,lprice,ltype;
    JButton binsert;
    
    public BookAdd(){
        //create
        fr = new JFrame();
        pmain = new JPanel();
        pgrid = new JPanel();
        pbutton = new JPanel();
        cb = new JComboBox();
        name = new JTextField();
        price = new JTextField();
        lname = new JLabel("Name");
        lprice = new JLabel("Price");
        ltype = new JLabel("Type");
        binsert = new JButton("Insert");
        //config
        pmain.setLayout(new BorderLayout());
        pgrid.setLayout(new GridLayout(3,2));
        pbutton.setLayout(new FlowLayout());
        
        //Add
        cb.addItem("General");
        cb.addItem("Computer");
        cb.addItem("Math&Sci");
        cb.addItem("Photo");
        cb.setSelectedItem("General");
        
        pgrid.add(lname);
        pgrid.add(name);
        pgrid.add(lprice);
        pgrid.add(price);
        pgrid.add(ltype);
        pgrid.add(cb);
        pbutton.add(binsert);
        pmain.add(pgrid,BorderLayout.CENTER);
        pmain.add(pbutton,BorderLayout.SOUTH);
        
        //Add Event
        binsert.addActionListener(this);
        
        fr.setSize(250, 130);
        fr.add(pmain);
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae){
        System.out.println("INSERTING");
        
        //add to collection
        String addname = name.getText();
        Double addprice = Double.parseDouble(price.getText());
        String addtype = cb.getSelectedItem().toString();
        Book addbook = new Book(addname,addprice,addtype);
        
        BookCollection.l.add(addbook);
//        BookCollection bookdebug = new BookCollection();
//        Book b = bookdebug.getBook(0);
//        System.out.println(b.getName());
        fr.dispose();
        JOptionPane.showMessageDialog(null, "Done it", "Successfully", JOptionPane.NO_OPTION);
    }
}
