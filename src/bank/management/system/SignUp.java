package bank.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class SignUp extends JFrame implements ActionListener {

    JRadioButton r1,r2,m1,m2;
    JButton next;
    JTextField textField1,textFName,textEmail,textadd,textcity,textpin,textstate;
    JDateChooser dateChooser;
    Random ran=new Random();
    long first4=(ran.nextLong()%9000L)+1000L;
    String first=" "+Math.abs(first4);
    SignUp()
    {
        super("APPLICATION FORM");

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(25,10,100,100);
        add(image);

        JLabel label1=new JLabel("APPLICATION FORM NO."+first);
        label1.setBounds(160,20,600,40);
//        label1.setForeground(Color.white);
        label1.setFont(new Font("Raleway",Font.BOLD,38));
        add(label1);

        JLabel label2=new JLabel("Page 1");
        label2.setFont(new Font("Raleway",Font.BOLD,22));
        label2.setBounds(350,70,600,30);
        add(label2);

        JLabel label3=new JLabel("Personal Details");
        label3.setFont(new Font("Raleway",Font.BOLD,22));
        label3.setBounds(300,100,600,30);
        add(label3);

        JLabel labelName=new JLabel("Name :");
        labelName.setBounds(100,190,100,30);
        labelName.setFont(new Font("Raleway",Font.BOLD,20));
        add(labelName);
        textField1=new JTextField(15);
        textField1.setBounds(300,190,400,30);
        textField1.setFont(new Font("Raleway",Font.BOLD,14));
        add(textField1);

        JLabel labelFName=new JLabel("Father's Name :");
        labelFName.setBounds(100,240,200,30);
        labelFName.setFont(new Font("Raleway",Font.BOLD,20));
        add(labelFName);
        textFName=new JTextField(15);
        textFName.setBounds(300,240,400,30);
        textFName.setFont(new Font("Raleway",Font.BOLD,14));
        add(textFName);

        JLabel DOB=new JLabel("Date Of Birth :");
        DOB.setFont(new Font("Raleway",Font.BOLD,20));
        DOB.setBounds(100,290,200,30);
        add(DOB);
        dateChooser=new JDateChooser();
        dateChooser.setForeground(new Color(105,105,105));
        dateChooser.setBounds(300,290,400,30);
        add(dateChooser);

        JLabel labelG=new JLabel("Gender :");
        labelG.setBounds(100,340,200,30);
        labelG.setFont(new Font("Raleway",Font.BOLD,20));
        add(labelG);

        r1=new JRadioButton("Male");
        r1.setFont(new Font("Raleway",Font.BOLD,14));
        r1.setBackground(new Color(222,255,228));
        r1.setBounds(300,340,60,30);
        add(r1);
        r2=new JRadioButton("Female");
        r2.setFont(new Font("Raleway",Font.BOLD,14));
        r2.setBackground(new Color(222,255,228));

        r2.setBounds(450,340,90,30);
        add(r2);
        ButtonGroup buttonGroup=new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);

        JLabel labelEmail=new JLabel("Email :");
        labelEmail.setBounds(100,390,200,30);
        labelEmail.setFont(new Font("Raleway",Font.BOLD,20));
        add(labelEmail);
        textEmail=new JTextField(15);
        textEmail.setFont(new Font("Raleway",Font.BOLD,14));
        textEmail.setBounds(300,390,400,30);
        add(textEmail);
        // msx,address,city,pin code, statee, next-btn

        JLabel labelMaried=new JLabel("Marital Status :");
        labelMaried.setFont(new Font("Raleway",Font.BOLD,20));
        labelMaried.setBounds(100,445,200,30);
        add(labelMaried);

        m1=new JRadioButton("Married");
        m1.setBounds(300,445,80,30);
        m1.setBackground(new Color(222,255,228));
        m1.setFont(new Font("Raleway",Font.BOLD,14));
        add(m1);

        m2=new JRadioButton("UnMarried");
        m2.setFont(new Font("Raleway",Font.BOLD,14));
        m2.setBackground(new Color(222,255,228));
        m2.setBounds(450,445,100,30);
        add(m2);
        ButtonGroup buttonGroup1=new ButtonGroup();
        buttonGroup1.add(m1);
        buttonGroup1.add(m2);



        JLabel labeladd=new JLabel("Address :");
        labeladd.setBounds(100,495,200,30);
        labeladd.setFont(new Font("Raleway",Font.BOLD,20));
        add(labeladd);
        textadd=new JTextField(15);
        textadd.setBounds(300,495,400,30);
        textadd.setFont(new Font("Raleway",Font.BOLD,14));
        add(textadd);



        JLabel labelcity=new JLabel("City :");
        labelcity.setFont(new Font("Raleway",Font.BOLD,20));
        labelcity.setBounds(100,540,200,30);
        add(labelcity);
        textcity=new JTextField(15);
        textcity.setFont(new Font("Raleway",Font.BOLD,14));
        textcity.setBounds(300,540,400,30);
        add(textcity);


        JLabel labelpin=new JLabel("Pin Code :");
        labelpin.setBounds(100,590,200,30);
        labelpin.setFont(new Font("Raleway",Font.BOLD,20));
        add(labelpin);
        textpin=new JTextField(15);
        textpin.setBounds(300,590,400,30);
        textpin.setFont(new Font("Raleway",Font.BOLD,14));
        add(textpin);


        JLabel labelstate=new JLabel("State :");
        labelstate.setFont(new Font("Raleway",Font.BOLD,20));
        labelstate.setBounds(100,640,200,30);
        add(labelstate);
        textstate=new JTextField(15);
        textstate.setFont(new Font("Raleway",Font.BOLD,14));
        textstate.setBounds(300,640,400,30);
        add(textstate);

        next=new JButton("Next");
        next.setBounds(600,700,100,30);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.white);
        next.addActionListener(this);
        add(next);


        getContentPane().setBackground(new Color(222,255,228));
        setLayout(null);
        setSize(850,800);
        setLocation(350,40);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String formno=first;
        String name=textField1.getText();
        String fname=textFName.getText();
        String dob=((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if (r1.isSelected())
        {
            gender="Male";
        } else if (r2.isSelected()) {
            gender="Female";
        }
        String email=textEmail.getText();
        String marital=null;
        if (m1.isSelected())
        {
            marital="Married";
        } else if (m2.isSelected()) {
            marital="Unmarried";
        }
        String address=textadd.getText();
        String pin=textpin.getText();
        String state=textstate.getText();
        String city=textcity.getText();

        try {
            if (textField1.getText().equals(""))
            {
                JOptionPane.showMessageDialog(null,"Fill all the Fields");
            }
            else{
                conn c1=new conn();
                String q="insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+pin+"','"+state+"')";
                c1.statement.executeUpdate(q);
                new signup2(first);
                setVisible(false);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new SignUp();
    }
}
