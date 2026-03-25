import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Poring extends JFrame implements MouseListener {

    static int count = 0;

    JLabel img;
    JLabel num;

    public Poring(){

        count++;

        ImageIcon icon = new ImageIcon("src/images.jpeg");

        img = new JLabel(icon);
        num = new JLabel("Poring : " + count, JLabel.CENTER);

        setLayout(new BorderLayout());

        add(img, BorderLayout.CENTER);
        add(num, BorderLayout.SOUTH);

        img.addMouseListener(this);

        setResizable(false);

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        pack();
        setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e){
        dispose();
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