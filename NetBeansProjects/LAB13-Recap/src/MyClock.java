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
import java.util.Calendar;
public class MyClock extends JLabel implements Runnable {
    
    public MyClock(){
        this.setHorizontalAlignment(JLabel.CENTER);
        this.setFont(new Font("Arial",Font.BOLD,40));
    }
    
    @Override
    public void run(){
        while(true){
            Calendar d = Calendar.getInstance();
            int sec = d.get(Calendar.SECOND);
            int min = d.get(Calendar.MINUTE);
            int hour = d.get(Calendar.HOUR_OF_DAY);

            //set text
            String time = String.format("%02d:%02d:%02d", hour,min,sec);
            this.setText(time);
            
            try{
                Thread.sleep(1000);
            }catch(Exception err){
                System.out.println(err.getMessage());
            }
        }
    }
}
