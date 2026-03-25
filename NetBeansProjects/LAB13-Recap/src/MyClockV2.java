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

public class MyClockV2 extends JLabel implements Runnable, MouseListener {
    int sec = 45;
    int min = 59;
    int hour = 0;
    private boolean paused = false;
    public MyClockV2(){
        this.setHorizontalAlignment(JLabel.CENTER);
        this.setFont(new Font("Arial",Font.BOLD,40));
        this.addMouseListener(this);
    }
    
    private synchronized void checkPaused(){
        while(paused){
            try{
                this.wait();
            }catch(InterruptedException ex){
                System.out.println("Captured Error when Thread Waiting");
            }
        }
    }
    
    public void pauseThread(){
        paused = true;
    }
    
    public synchronized void resumeThread(){
        paused = false;
        this.notify(); //wake up obj MyClockV2 but obj that wake up  is obj that thread running is monitoring
    }
    
    public void run(){
        while (true){
            checkPaused();
            
            sec += 1;
            if(sec == 60){
                min += 1;
                sec = 0;
            }
            if(min == 60){
                hour += 1;
                min = 0;
            }
            if(hour == 24){
                hour = 0;
            }
            
            String time = String.format("%02d:%02d:%02d", hour,min,sec);
            this.setText(time);
            
            try{
                Thread.sleep(1000);
            }catch(Exception err){
                System.out.println(err.getMessage());
            }
        }
    }
    
    @Override
    public void mouseClicked(MouseEvent me){
        if(this.paused == false){
            System.out.println("Pausing");
            this.pauseThread();
        }
        else if(this.paused == true){
            System.out.println("Continuning");
            this.resumeThread();
        }
    }
    @Override
    public void mousePressed(MouseEvent me){}
    @Override
    public void mouseReleased(MouseEvent me){}
    @Override
    public void mouseEntered(MouseEvent me){}
    @Override
    public void mouseExited(MouseEvent me){}
}
