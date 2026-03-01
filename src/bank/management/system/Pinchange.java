package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Pinchange extends JFrame implements ActionListener {
    JButton b1,b2;
    JPasswordField p1,p2;
    String pin;
    Pinchange(String pin)
    {
        this.pin=pin;
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2=i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,1550,830);
        add(image);

        JLabel l1=new JLabel("CHANGE PIN");
        l1.setBounds(430,160,400,30);
        l1.setFont(new Font("Style",Font.BOLD,20));
        l1.setForeground(Color.white);
        image.add(l1);

        JLabel l2=new JLabel("New PIN: ");
        l2.setBounds(430,210,400,30);
        l2.setFont(new Font("Style",Font.BOLD,16));
        l2.setForeground(Color.white);
        image.add(l2);
        p1=new JPasswordField();
        p1.setBackground(new Color(65,125,128));
        p1.setForeground(Color.white);
        p1.setBounds(600,210,180,25);
        p1.setFont(new Font("Style",Font.BOLD,18));
        image.add(p1);


        JLabel l3=new JLabel("Re-enter New PIN: ");
        l3.setBounds(430,250,400,30);
        l3.setFont(new Font("Style",Font.BOLD,16));
        l3.setForeground(Color.white);
        image.add(l3);
        p2=new JPasswordField();
        p2.setBackground(new Color(65,125,128));
        p2.setForeground(Color.white);
        p2.setBounds(600,250,180,25);
        p2.setFont(new Font("Style",Font.BOLD,18));
        image.add(p2);


        b1=new JButton("CHANGE");
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.white);
        b1.setBounds(700,362,150,35);
        b1.addActionListener(this);
        image.add(b1);
        b2=new JButton("CANCEL");
        b2.setBackground(new Color(65,125,128));
        b2.setForeground(Color.white);
        b2.setBounds(700,405,150,35);
        b2.addActionListener(this);
        image.add(b2);

        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String pin1=p1.getText();
            String pin2=p2.getText();

            if (!pin1.equals(pin2))
            {
                JOptionPane.showMessageDialog(null,"Entered PIN does not match");
                return;
            }
            if (e.getSource()==b1)
            {
                if (p1.getText().equals(""))
                {
                    JOptionPane.showMessageDialog(null,"Enter New PIN");
                    return;
                }
                if (p2.getText().equals(""))
                {
                    JOptionPane.showMessageDialog(null,"Re-entered New PIN");
                    return;
                }

                conn c=new conn();
                String q1="update bank set pin = '"+pin1+"' where pin = '"+pin+"'";
                String q2="update login set pin = '"+pin1+"' where pin = '"+pin+"'";
                String q3="update signupthree set pin = '"+pin1+"' where pin = '"+pin+"'";

                c.statement.executeUpdate(q1);
                c.statement.executeUpdate(q2);
                c.statement.executeUpdate(q3);

                JOptionPane.showMessageDialog(null,"PIN Changed Successfully");
                setVisible(false);
                new main_class(pin);
            }
            if (e.getSource()==b2)
            {
                setVisible(false);
                new main_class(pin);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Pinchange("");

    }
}
