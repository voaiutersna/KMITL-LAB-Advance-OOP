import javax.swing.*;
public class Main {

    public static void main(String[] args){

//        new PoringConstructor();
        
        
        JFrame fr = new JFrame("Clock");

        //เลือกตัวที่ต้องการ

//        DigitalClock clock = new DigitalClock();
        MyClock clock = new MyClock();

//
        Thread t = new Thread(clock);
//
        t.start();
//
        fr.add(clock);
//
        fr.setSize(300,200);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fr.setVisible(true);

    }

}