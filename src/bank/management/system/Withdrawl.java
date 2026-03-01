package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class Withdrawl extends JFrame implements ActionListener {
    JTextField textField1;
    JButton b1,b2;
    String pin;

    Withdrawl(String pin)
    {
        this.pin=pin;
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2=i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,1550,830);
        add(image);
        JLabel l1=new JLabel("PLEASE ENTER YOUR AMOUNT");
        l1.setBounds(480,210,400,30);
        l1.setFont(new Font("Style",Font.BOLD,18));
        l1.setForeground(Color.white);
        image.add(l1);
        textField1=new JTextField(15);
        textField1.setBounds(470,240,350,30);
        textField1.setFont(new Font("Raleway",Font.BOLD,16));
        textField1.setBackground(new Color(65,125,128));
        textField1.setForeground(Color.white);
        image.add(textField1);
        JLabel l2=new JLabel("MAXIMUM WITHDRAWAL IS RS.10,000");
        l2.setBounds(470,170,400,30);
        l2.setFont(new Font("Style",Font.BOLD,18));
        l2.setForeground(Color.white);
        image.add(l2);

        b1=new JButton("WITHDRAWAL");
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
        if (e.getSource()==b1) {


            try {
                String amount = textField1.getText();
                Date date = new Date();
                if (textField1.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Please enter amount you want to withdrawal");
                    return;
                }
                    conn c = new conn();
                    ResultSet resultSet = c.statement.executeQuery("select * from bank where pin = '" + pin + "'");
                    int balance = 0;
                    while (resultSet.next()) {
                        if (resultSet.getString("type").equals("Deposite")) {
                            balance += Integer.parseInt(resultSet.getString("amount"));
                        } else {
                            balance -= Integer.parseInt(resultSet.getString("amount"));
                        }
                    }
                    if (balance < Integer.parseInt(amount)) {
                        JOptionPane.showMessageDialog(null, "Insufficient balance");
                        return;
                    }
                    c.statement.executeUpdate("insert into bank values('" + pin + "','" + date + "','Withdrawal','" + amount + "')");
                    JOptionPane.showMessageDialog(null, "Rs. " + amount + " Debited Successfully");
                    setVisible(false);
                    new main_class(pin);
                }

            catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource()==b2)
        {
            setVisible(false);
            new main_class(pin);
        }
    }

    public static void main(String[] args) {
        new Withdrawl("");
    }
}
