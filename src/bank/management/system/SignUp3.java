package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class SignUp3 extends JFrame implements ActionListener {
    JRadioButton r1,r2,r3,r4;
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    JButton b1,b2;
    String formno;
    SignUp3(String formno)
    {
        this.formno=formno;
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(150,5,100,100);
        add(image);
        JLabel l1=new JLabel("Page 3:");
        l1.setBounds(300,40,600,40);
        l1.setFont(new Font("Raleway",Font.BOLD,22));
        add(l1);
        JLabel l2=new JLabel("Account Details");
        l2.setBounds(300,70,600,40);
        l2.setFont(new Font("Raleway",Font.BOLD,22));
        add(l2);
        JLabel l3=new JLabel("Form No:");
        l3.setBounds(670,5,100,30);
        l3.setFont(new Font("Raleway",Font.BOLD,18));
        add(l3);
        JLabel l13=new JLabel(formno);
        l13.setFont(new Font("Raleway",Font.BOLD,18));
        l13.setBounds(760,5,100,30);
        add(l13);

        JLabel l4=new JLabel("Account Type:");
        l4.setBounds(100,130,200,30);
        l4.setFont(new Font("Raleway",Font.BOLD,22));
        add(l4);
        r1=new JRadioButton("Saving Account");
        r1.setBounds(100,170,200,30);
        r1.setFont(new Font("Raleway",Font.BOLD,18));
        r1.setBackground(new Color(200,252,252));
        add(r1);
        r2=new JRadioButton("Fixed Deposite Account");
        r2.setBounds(400,170,300,30);
        r2.setFont(new Font("Raleway",Font.BOLD,18));
        r2.setBackground(new Color(200,252,252));
        add(r2);
        r3=new JRadioButton("Current Account");
        r3.setBounds(100,210,200,30);
        r3.setFont(new Font("Raleway",Font.BOLD,18));
        r3.setBackground(new Color(200,252,252));
        add(r3);
        r4=new JRadioButton("Recurring Deposite Account");
        r4.setBounds(400,210,300,30);
        r4.setFont(new Font("Raleway",Font.BOLD,18));
        r4.setBackground(new Color(200,252,252));
        add(r4);
        ButtonGroup buttonGroup=new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);
        buttonGroup.add(r3);
        buttonGroup.add(r4);


        JLabel l5=new JLabel("Card Number:");
        l5.setBounds(100,270,200,30);
        l5.setFont(new Font("Raleway",Font.BOLD,22));
        add(l5);

        JLabel l6=new JLabel("(Your 16-digit Card Number)");
        l6.setBounds(100,295,200,30);
        l6.setFont(new Font("Raleway",Font.BOLD,12));
        add(l6);

        JLabel l7=new JLabel("XXXX-XXXX-XXXX-4841");
        l7.setBounds(370,270,300,30);
        l7.setFont(new Font("Raleway",Font.BOLD,20));
        add(l7);

        JLabel l8=new JLabel("(It would appear on atm card/cheque Book and Statements)");
        l8.setBounds(370,295,350,30);
        l8.setFont(new Font("Raleway",Font.BOLD,12));
        add(l8);

        JLabel l9=new JLabel("PIN: ");
        l9.setBounds(100,350,200,30);
        l9.setFont(new Font("Raleway",Font.BOLD,22));
        add(l9);
        JLabel l10=new JLabel("(4-digit Password)");
        l10.setBounds(100,380,200,30);
        l10.setFont(new Font("Raleway",Font.BOLD,14));
        add(l10);
        JLabel l11=new JLabel("XXXX");
        l11.setBounds(370,350,200,30);
        l11.setFont(new Font("Raleway",Font.BOLD,22));
        add(l11);


        JLabel l12=new JLabel("Service Required: ");
        l12.setBounds(100,430,200,30);
        l12.setFont(new Font("Raleway",Font.BOLD,22));
        add(l12);

        c1=new JCheckBox("ATM CARD");

        c1.setBounds(100,470,200,30);
        c1.setFont(new Font("Raleway",Font.BOLD,18));
        c1.setBackground(new Color(200,252,252));
        add(c1);
        c2=new JCheckBox("Internet Banking");
        c2.setBounds(400,470,200,30);
        c2.setFont(new Font("Raleway",Font.BOLD,18));
        c2.setBackground(new Color(200,252,252));
        add(c2);
        c3=new JCheckBox("Mobile Banking");

        c3.setBounds(100,510,200,30);
        c3.setFont(new Font("Raleway",Font.BOLD,18));
        c3.setBackground(new Color(200,252,252));
        add(c3);
        c4=new JCheckBox("EMAIL Alters");

        c4.setBounds(400,510,200,30);
        c4.setFont(new Font("Raleway",Font.BOLD,18));
        c4.setBackground(new Color(200,252,252));
        add(c4);
        c5=new JCheckBox("Cheque Book");
        c5.setBounds(100,550,200,30);
        c5.setFont(new Font("Raleway",Font.BOLD,18));
        c5.setBackground(new Color(200,252,252));
        add(c5);
        c6=new JCheckBox("E-Statement");
        c6.setBounds(400,550,200,30);
        c6.setFont(new Font("Raleway",Font.BOLD,18));
        c6.setBackground(new Color(200,252,252));
        add(c6);

        c7=new JCheckBox("I here by declares that the above entered details correct to the best of my knowledge.");

        c7.setBounds(100,635,700,30);
        c7.setFont(new Font("Raleway",Font.BOLD,14));
        c7.setBackground(new Color(200,252,252));
        add(c7);

        b1=new JButton("Submit");
        b1.setBounds(250,680,100,30);
        b1.setFont(new Font("Raleway",Font.BOLD,18));
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.white);
        b1.addActionListener(this);
        add(b1);
        b2=new JButton("Cancel");
        b2.setBounds(420,680,100,30);
        b2.setFont(new Font("Raleway",Font.BOLD,18));
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.white);
        b2.addActionListener(this);
        add(b2);








        setLayout(null);
        setSize(850,800);
        setLocation(350,40);
        getContentPane().setBackground(new Color(200,252,252));
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String actype=null;
        if (r1.isSelected())
        {
            actype="Saving Account";
        } else if (r2.isSelected()) {
            actype="Fixed Deposite Account";
        } else if (r3.isSelected()) {
            actype="Current Account";

        } else if (r4.isSelected()) {
            actype="Recurring Deposite Account";

        }
        Random ran=new Random();
        long frist7=(ran.nextLong()%90000000L)+1409963000000000L;
        String cardno=""+Math.abs(frist7);
        long first3=(ran.nextLong()%9000L)+1000L;
        String pin=""+Math.abs(first3);
        String fac="";
        if (c1.isSelected())
        {
            fac=fac+"ATM CARD";
        } else if (c2.isSelected()) {
            fac=fac+"Internet Banking";

        } else if (c3.isSelected()) {
            fac=fac+"Mobile Banking";

        } else if (c4.isSelected()) {
            fac=fac+"EMAIL Alters";

        } else if (c5.isSelected()) {
            fac=fac+"Cheque Book";

        } else if (c6.isSelected()) {
            fac=fac+"E-Statement";
            
        }
        try{
            if (e.getSource()==b1)
            {
                if (actype.equals(""))
                {
                    JOptionPane.showMessageDialog(null,"Fill all the filed");
                }else {
                    conn c1=new conn();
                    String q1="insert into signupthree values('"+formno+"','"+actype+"','"+cardno+"','"+pin+"','"+fac+"')";
                    String q2="insert into login values('"+formno+"','"+cardno+"','"+pin+"')";
                    c1.statement.executeUpdate(q1);
                    c1.statement.executeUpdate(q2);
                    JOptionPane.showMessageDialog(null,"Card No : "+cardno+"\n Pin : "+pin);
                    new Deposite(pin);
                    setVisible(false);

                }
            } else if (e.getSource()==b2) {
                System.exit(0);

            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SignUp3("");
    }
}
