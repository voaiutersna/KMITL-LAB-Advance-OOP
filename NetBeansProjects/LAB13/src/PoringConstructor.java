import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PoringConstructor implements ActionListener {

    JFrame fr;
    JButton add;

    public PoringConstructor(){

        fr = new JFrame("Poring Constructor");

        add = new JButton("Add");

        fr.setLayout(new FlowLayout());

        fr.add(add);

        add.addActionListener(this);

        fr.setSize(200,200);

        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        fr.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        new Poring();
    }
}