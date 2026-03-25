/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
import java.awt.*;
import javax.swing.*;
public class TellerGUI {
    
    // STEP0: Attribute
    private JFrame fr;
    private JPanel pMain, pButton, pProcess;
    private JButton bDeposit, bWithdraw, bExit;
    private JLabel lBalance, lAmount, lCurrBalance;
    private JTextField txt;
    
    
    public TellerGUI(){
        // STEP1: Create
        fr = new JFrame("Banking System!");
        pMain = new JPanel();
        pProcess = new JPanel();
        pButton = new JPanel();
        bDeposit = new JButton("Deposit");
        bWithdraw = new JButton("Withdraw");
        bExit = new JButton("Exit");
        lBalance = new JLabel("Balance");
        lAmount = new JLabel("Amount");
        lCurrBalance = new JLabel("6000");
        txt = new JTextField();
        // STEP2: Config
        pMain.setLayout(new GridLayout(2,1));
        pProcess.setLayout(new GridLayout(2,2));
        pButton.setLayout(new FlowLayout());
        
        // STEP3: Add
        pProcess.add(lBalance);
        pProcess.add(lCurrBalance);
        pProcess.add(lAmount);
        pProcess.add(txt);
        
        pButton.add(bDeposit);
        pButton.add(bWithdraw);
        pButton.add(bExit);
        
        pMain.add(pProcess);
        pMain.add(pButton);
        fr.add(pMain);
        
        // STEP4: Last config
        fr.setSize(300,200);
        fr.setVisible(true);
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
