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
import java.util.ArrayList;
public class BookView implements ActionListener, WindowListener {
    //Attribute
    JFrame fr;
    JPanel pmain, pgrid, pindex, pbutton;
    JComboBox cb;
    JTextField pagi,name,price;
    JLabel lname,lprice,ltype;
    JButton prev,next,add,delete,update;
    
    public BookView(){
        //create
        fr = new JFrame();
        pmain = new JPanel();
        pgrid = new JPanel();
        pindex = new JPanel();
        pbutton = new JPanel();
        cb = new JComboBox();
        pagi = new JTextField("0",5);
        name = new JTextField();
        price = new JTextField();
        lname = new JLabel("Name");
        lprice = new JLabel("Price");
        ltype = new JLabel("Type");
        prev = new JButton("<<<");
        next = new JButton(">>>");
        add = new JButton("Add");
        delete = new JButton("Delete");
        update = new JButton("Update");
        
        //config
        pmain.setLayout(new BorderLayout());
        pgrid.setLayout(new GridLayout(3,2));
        pindex.setLayout(new FlowLayout());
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
        pindex.add(prev);
        pindex.add(pagi);
        pindex.add(next);
        pbutton.add(add);
        pbutton.add(update);
        pbutton.add(delete);
        
        pmain.add(pgrid,BorderLayout.NORTH);
        pmain.add(pindex,BorderLayout.CENTER);
        pmain.add(pbutton,BorderLayout.SOUTH);
        
        //Add Event
        add.addActionListener(this);
        update.addActionListener(this);
        delete.addActionListener(this);
        prev.addActionListener(this);
        next.addActionListener(this);
        fr.addWindowListener(this);
        fr.setSize(250, 150);
        fr.add(pmain);
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        
    }
    @Override
    public void actionPerformed(ActionEvent ae){
        Object source = ae.getSource();
        String sourcename = ae.getActionCommand();
        
        if(source == add){
            BookAdd gui = new BookAdd();
        }
        if(source == update){
            int index = Integer.parseInt(pagi.getText());
            String addname = name.getText();
            Double addprice = Double.parseDouble(price.getText());
            String addtype = cb.getSelectedItem().toString();
            Book addbook = new Book(addname,addprice,addtype);
            
            //update
            BookCollection.updateBook(index, addbook);
//            BookCollection bookdebug = new BookCollection();
//            Book b = bookdebug.getBook(0);
//            System.out.println(b.getName());
            JOptionPane.showMessageDialog(null, "Done it", "UpdateCommand", JOptionPane.NO_OPTION);
        }
        if(source == delete){
            int index = Integer.parseInt(pagi.getText());
            //delete
            BookCollection.deleteBook(index);
            JOptionPane.showMessageDialog(null, "Done it", "DeleteCommand", JOptionPane.NO_OPTION);
        }
        if(source == next){
            int index = Integer.parseInt(pagi.getText()) + 1;
            if (BookCollection.checksize(index) == false){
            }else{
                Book b = BookCollection.getBook(index);
                String showname = b.getName();
                String showprice = String.valueOf(b.getPrice());
                String showtype = b.getType();
                name.setText(showname);
                price.setText(showprice);
                cb.setSelectedItem(showtype);
                int pagiupdate = index;
                pagi.setText(String.valueOf(pagiupdate));
            }
        }
        if(source == prev){
            int index = Integer.parseInt(pagi.getText()) - 1;
            if (BookCollection.checksize(index) == false){
            }else{
                Book b = BookCollection.getBook(index);
                String showname = b.getName();
                String showprice = String.valueOf(b.getPrice());
                String showtype = b.getType();
                name.setText(showname);
                price.setText(showprice);
                cb.setSelectedItem(showtype);
                int pagiupdate = index;
                pagi.setText(String.valueOf(pagiupdate));
            }
        }
        
    }
    
    //File loading Handler
    @Override
    public void windowOpened(WindowEvent we){
        System.out.println("Loading data");
        try (
            FileInputStream fIn = new FileInputStream("src/Book.data");
            ObjectInputStream in = new ObjectInputStream(fIn)
            ){
            BookCollection.l = (ArrayList<Book>) in.readObject();
            Book b = BookCollection.getBook(0);
            name.setText(b.getName());
            price.setText(String.valueOf(b.getPrice()));
            cb.setSelectedItem(b.getType());
        }catch(IOException err){
                    System.out.println("Error captured Read");
                }catch(ClassNotFoundException err){
                    System.out.println("Class not found");
        }

    //File Saving Handler
    }
    @Override
    public void windowClosing(WindowEvent we){
        System.out.println("Saving data");
        System.out.println(BookCollection.l);
        //Write Process
        try (FileOutputStream fOut = new FileOutputStream("src/Book.data");ObjectOutputStream oout = new ObjectOutputStream(fOut)){
            oout.writeObject(BookCollection.l);
            System.out.println("Writing test");
        }catch( IOException err){
            err.printStackTrace();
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
