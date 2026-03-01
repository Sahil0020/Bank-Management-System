package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Mini extends JFrame implements ActionListener {
    String pin;
    JButton b1;
    Mini(String pin)
    {
        this.pin=pin;
        JLabel label1=new JLabel();
        label1.setBounds(20,140,400,250);
        add(label1);

        JLabel label2=new JLabel("MINI STATEMENT");
        label2.setFont(new Font("System",Font.BOLD,18));
        label2.setBounds(150,20,200,20);
        add(label2);
        JLabel label3=new JLabel();
        label3.setBounds(20,80,300,20);
        add(label3);
        JLabel label4=new JLabel();
        label4.setBounds(20,440,300,20);
        label4.setFont(new Font("System",Font.BOLD,15));
        add(label4);

        try {
            conn c=new conn();
            ResultSet resultSet=c.statement.executeQuery("Select * from login where pin = '"+pin+"'");
            while (resultSet.next())
            {
                label3.setText("Card Number: "+resultSet.getString("card_no").substring(0,4)+"XXXXXXXX"+resultSet.getString("card_no").substring(12));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            int balance=0;
            conn c=new conn();
            ResultSet resultSet=c.statement.executeQuery("Select * from bank where pin = '"+pin+"'");
            while (resultSet.next())
            {
                label1.setText(label1.getText()+"<html>"+resultSet.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+resultSet.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+resultSet.getString("amount")+"<br><br><html>");
                if (resultSet.getString("type").equals("Deposite"))
                {
                  balance+=Integer.parseInt(resultSet.getString("amount"));

                }else {
                    balance-=Integer.parseInt(resultSet.getString("amount"));
                }
            }
            label4.setText("Your Total Balance is Rs. "+balance);
        } catch (Exception e) {
            e.printStackTrace();
        }
        b1=new JButton("EXIT");
        b1.setForeground(Color.white);
        b1.setBackground(Color.BLACK);
        b1.addActionListener(this);
        b1.setBounds(20,500,100,25);
        add(b1);

        getContentPane().setBackground(new Color(255,204,204));
        setLayout(null);
        setSize(450,600);
        setLocation(20,20);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new Mini("");
    }
}
