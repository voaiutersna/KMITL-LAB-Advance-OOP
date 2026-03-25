import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Calendar;

public class MyClock extends JLabel implements Runnable, MouseListener {

    boolean pause = false;

    int sec = 0;
    int min = 0;
    int hour = 0;

    public MyClock(){

        setHorizontalAlignment(JLabel.CENTER);

        setFont(new Font("Arial",Font.BOLD,40));

        addMouseListener(this);
    }

    public void run(){

        while(true){

            if(!pause){

                sec++;

                if(sec == 60){
                    sec = 0;
                    min++;
                }

                if(min == 60){
                    min = 0;
                    hour++;
                }

                String time =
                String.format("%02d:%02d:%02d",hour,min,sec);

                setText(time);
            }

            try{
                Thread.sleep(1000);
            }catch(Exception e){}
        }
    }

    @Override
    public void mouseClicked(MouseEvent e){
        pause = !pause;
    }

    @Override
    public void mousePressed(MouseEvent e){}
    @Override
    public void mouseReleased(MouseEvent e){}
    @Override
    public void mouseEntered(MouseEvent e){}
    @Override
    public void mouseExited(MouseEvent e){}
}