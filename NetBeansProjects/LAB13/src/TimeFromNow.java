import javax.swing.*;
import java.awt.*;
import java.util.Calendar;

public class TimerFromNow extends JLabel implements Runnable{

    int sec;
    int min;
    int hour;

    public TimerFromNow(){

        setHorizontalAlignment(JLabel.CENTER);
        setFont(new Font("Arial",Font.BOLD,40));

        Calendar d = Calendar.getInstance();

        sec = d.get(Calendar.SECOND);
        min = d.get(Calendar.MINUTE);
        hour = d.get(Calendar.HOUR_OF_DAY);
    }

    public void run(){

        while(true){

            sec++;

            if(sec==60){
                sec=0;
                min++;
            }

            if(min==60){
                min=0;
                hour++;
            }

            if(hour==24){
                hour=0;
            }

            String time =
            String.format("%02d:%02d:%02d",hour,min,sec);

            setText(time);

            try{
                Thread.sleep(1000);
            }catch(Exception e){}
        }
    }
}