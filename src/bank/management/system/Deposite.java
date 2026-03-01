package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class Deposite extends JFrame implements ActionListener {
    String pin;
    JTextField textField1;
    JButton b1,b2;
    Deposite(String pin)
    {
        this.pin=pin;

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2=i1.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,1550,830);
        add(image);

        JLabel l1=new JLabel("ENTER AMOUNT YOU WANT TO DEPOSITE");
        l1.setBounds(470,180,400,30);
        l1.setFont(new Font("Style",Font.BOLD,16));
        l1.setForeground(Color.white);
        image.add(l1);
        textField1=new JTextField(15);
        textField1.setBounds(470,230,320,30);
        textField1.setFont(new Font("Raleway",Font.BOLD,16));
        textField1.setBackground(new Color(65,125,128));
        textField1.setForeground(Color.white);
        image.add(textField1);

        b1=new JButton("DEPOSITE");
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
        setVisible(true);
        setSize(1550,1080);
        setLocation(0,0);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {


            String amount = textField1.getText();
            Date date = new Date();
            if (e.getSource()==b1)
            {
                if (textField1.getText().equals(""))
                {
                    JOptionPane.showMessageDialog(null,"Please Enter The Amount You Want To Deposite");
                }else {
                    conn c=new conn();
                    c.statement.executeUpdate("insert into bank value('"+pin+"','"+date+"','Deposite','"+amount+"')");
                    JOptionPane.showMessageDialog(null,"Rs. "+amount+" Deposite Successfully");
                    setVisible(false);
                    new main_class(pin);
                }
            } else if (e.getSource()==b2) {
                setVisible(false);
                new main_class(pin);

            }

        }catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Deposite("");
    }
}
