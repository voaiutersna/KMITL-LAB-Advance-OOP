/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Health check");
        ClockGUI clock = new ClockGUI();
        Thread t = new Thread(clock);
        t.start();
        
//        LogGUI gui = new LogGUI();
    }
}
