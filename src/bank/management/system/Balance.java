package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Balance extends JFrame implements ActionListener {
    JTextField textField1;
    JLabel l2;
    JButton b1;
    String pin;
    Balance(String pin)
    {
        this.pin=pin;
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2=i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,1550,830);
        add(image);
        JLabel l1=new JLabel("YOUR CURRENT BALANCE IS ");
        l1.setBounds(430,170,400,30);
        l1.setFont(new Font("Style",Font.BOLD,18));
        l1.setForeground(Color.white);
        image.add(l1);

        l2=new JLabel();
        l2.setBounds(430,210,400,30);
        l2.setFont(new Font("Style",Font.BOLD,18));
        l2.setForeground(Color.white);
        image.add(l2);
        b1=new JButton("BACK");
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.white);
        b1.setBounds(700,406,150,35);
        b1.addActionListener(this);
        image.add(b1);

        int balance=0;
        try {
            conn c=new conn();
            ResultSet resultSet=c.statement.executeQuery("select * from bank where pin = '"+pin+"'");
            while (resultSet.next())
            {
                if (resultSet.getString("type").equals("Deposite"))
                {
                    balance+=Integer.parseInt(resultSet.getString("amount"));
                }else {
                    balance -=Integer.parseInt(resultSet.getString("amount"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        l2.setText(""+balance);

        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new main_class(pin);

    }

    public static void main(String[] args) {
        new Balance("");
    }
}
