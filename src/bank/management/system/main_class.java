package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class main_class extends JFrame implements ActionListener {
    JButton b1,b2,b3,b4,b5,b6,b7,b8;
    String pin;
    main_class(String pin)
    {
        this.pin=pin;
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2=i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,1550,830);
        add(image);

        JLabel  l1=new JLabel("Please Select Your Transaction");
        l1.setBounds(450,200,400,30);
        l1.setForeground(Color.white);
        l1.setFont(new Font("Raleway",Font.BOLD,22));
        image.add(l1);

        b1=new JButton("DEPOSITE");
        b1.setBounds(410,270,180,35);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.white);
        b1.addActionListener(this);
        image.add(b1);

        b2=new JButton("CASH WITHDRAWL");
        b2.setBounds(670,270,180,35);
        b2.setBackground(new Color(65,125,128));
        b2.setForeground(Color.white);
        b2.addActionListener(this);
        image.add(b2);

        b3=new JButton("FAST CASH");
        b3.setBounds(410,318,180,35);
        b3.setBackground(new Color(65,125,128));
        b3.setForeground(Color.white);
        b3.addActionListener(this);
        image.add(b3);

        b4=new JButton("MINI STATEMENT");
        b4.setBounds(670,318,180,35);
        b4.setBackground(new Color(65,125,128));
        b4.setForeground(Color.white);
        b4.addActionListener(this);
        image.add(b4);

        b5=new JButton("PIN CHANGE");
        b5.setBounds(410,365,180,35);
        b5.setBackground(new Color(65,125,128));
        b5.setForeground(Color.white);
        b5.addActionListener(this);
        image.add(b5);

        b6=new JButton("BALANCE ENQUERY");
        b6.setBounds(670,362,180,35);
        b6.setBackground(new Color(65,125,128));
        b6.setForeground(Color.white);
        b6.addActionListener(this);
        image.add(b6);

        b7=new JButton("EXIT");
        b7.setBounds(670,406,180,35);
        b7.setBackground(new Color(65,125,128));
        b7.setForeground(Color.white);
        b7.addActionListener(this);
        image.add(b7);
        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==b1)
        {
            new Deposite(pin);
            setVisible(false);
        } else if (e.getSource()==b7) {
            System.exit(0);

        } else if (e.getSource()==b2) {
            new Withdrawl(pin);
            setVisible(false);

        } else if (e.getSource()==b6) {
            setVisible(false);
            new Balance(pin);
        }else if (e.getSource()==b3)
        {
            setVisible(false);
            new FastCash(pin);
        } else if (e.getSource()==b5) {
            setVisible(false);
            new Pinchange(pin);

        } else if (e.getSource()==b4) {
            setVisible(false);
            new Mini(pin);
        }
    }

    public static void main(String[] args) {
        new main_class("");
    }
}
