/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
import javax.swing.*;
public class MyFrame {
    public static void main(String[] args) {
        JFrame fr = new JFrame("My Clock");
//        MyClock clock = new MyClock();
        MyClockV2 clock = new MyClockV2();
        Thread t = new Thread(clock);
        t.start();
        
        fr.add(clock);
        fr.setSize(300, 200);
        
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
