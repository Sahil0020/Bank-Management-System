package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class signup2 extends JFrame implements ActionListener {
    String formno;

    JComboBox comboBox1,comboBox2,comboBox3,comboBox4,comboBox5;
    JTextField textpan,textadhar;
    JRadioButton r1,r2,e1,e2;
    JButton next;
    signup2(String formno)
    {
        super("APPLICATION FORM");
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(150,10,100,100);
        add(image);


        this.formno=formno;

        JLabel l1=new JLabel("Page 2 :-");
        l1.setBounds(300,40,600,40);
        l1.setFont(new Font("Raleway",Font.BOLD,22));
        add(l1);

        JLabel l2=new JLabel("Additional Details");
        l2.setFont(new Font("Raleway",Font.BOLD,22));
        l2.setBounds(300,70,600,40);
        add(l2);

        JLabel l3=new JLabel("Religion :");
        l3.setBounds(100,150,200,30);
        l3.setFont(new Font("Raleway",Font.BOLD,18));
        add(l3);
        String religion[]={"Hindu","Muslim","Sikh","Christian","Others"};
        comboBox1=new JComboBox<>(religion);
        comboBox1.setFont(new Font("Raleway",Font.BOLD,14));
        comboBox1.setBackground(new Color(252,208,76));
        comboBox1.setBounds(300,150,320,30);
        add(comboBox1);

        JLabel l4=new JLabel("Category :");
        l4.setFont(new Font("Raleway",Font.BOLD,18));
        l4.setBounds(100,210,200,30);
        add(l4);
        String Category[]={"General","OBC","SC","ST","Others"};
        comboBox2=new JComboBox<>(Category);
        comboBox2.setFont(new Font("Raleway",Font.BOLD,14));
        comboBox2.setBackground(new Color(252,208,76));
        comboBox2.setBounds(300,210,320,30);
        add(comboBox2);

        JLabel l5=new JLabel("Income :");
        l5.setFont(new Font("Raleway",Font.BOLD,18));
        l5.setBounds(100,270,200,30);
        add(l5);
        String Income[]={"Null","<1,50,000","<2,50,000","<5,00,000","upto 10,00,000"};
        comboBox3=new JComboBox<>(Income);
        comboBox3.setFont(new Font("Raleway",Font.BOLD,14));
        comboBox3.setBackground(new Color(252,208,76));
        comboBox3.setBounds(300,270,320,30);
        add(comboBox3);

        JLabel l6=new JLabel("Educational :");
        l6.setFont(new Font("Raleway",Font.BOLD,18));
        l6.setBounds(100,330,200,30);
        add(l6);
        String Educational[]={"Non-Graduate","Graduate","Post-Graduate","Doctrate","Others"};
        comboBox4=new JComboBox<>(Educational);
        comboBox4.setFont(new Font("Raleway",Font.BOLD,14));
        comboBox4.setBackground(new Color(252,208,76));
        comboBox4.setBounds(300,330,320,30);
        add(comboBox4);


        JLabel l7=new JLabel("Occupation :");
        l7.setFont(new Font("Raleway",Font.BOLD,18));
        l7.setBounds(100,390,200,30);
        add(l7);
        String Occupation[]={"Salaried","Self-Employed","Business","Student","Retried","Others"};
        comboBox5=new JComboBox<>(Occupation);
        comboBox5.setFont(new Font("Raleway",Font.BOLD,14));
        comboBox5.setBackground(new Color(252,208,76));
        comboBox5.setBounds(300,390,320,30);
        add(comboBox5);



        JLabel l8=new JLabel("PAN Number :");
        l8.setFont(new Font("Raleway",Font.BOLD,18));
        l8.setBounds(100,450,200,30);
        add(l8);
        textpan=new JTextField(15);
        textpan.setBounds(300,450,320,30);
        textpan.setFont(new Font("Raleway",Font.BOLD,18));
        add(textpan);

        JLabel l9=new JLabel("Aadhar Number :");
        l9.setFont(new Font("Raleway",Font.BOLD,15));
        l9.setBounds(100,510,200,30);
        add(l9);
        textadhar=new JTextField(15);
        textadhar.setBounds(300,510,320,30);
        textadhar.setFont(new Font("Raleway",Font.BOLD,15));
        add(textadhar);

        JLabel l10=new JLabel("Senior Citizen :");
        l10.setFont(new Font("Raleway",Font.BOLD,15));
        l10.setBounds(100,570,200,30);
        add(l10);
        r1=new JRadioButton("Yes");
        r1.setBounds(300,570,100,30);
        r1.setFont(new Font("Raleway",Font.BOLD,15));
        r1.setBackground(new Color(252,208,76));
        add(r1);
        r2=new JRadioButton("No");
        r2.setBounds(400,570,100,30);
        r2.setFont(new Font("Raleway",Font.BOLD,15));
        r2.setBackground(new Color(252,208,76));
        add(r2);
        ButtonGroup buttonGroup1=new ButtonGroup();
        buttonGroup1.add(r1);
        buttonGroup1.add(r2);


        JLabel l11=new JLabel("Existing Account :");
        l11.setFont(new Font("Raleway",Font.BOLD,15));
        l11.setBounds(100,630,200,30);
        add(l11);
        e1=new JRadioButton("Yes");
        e1.setBounds(300,630,100,30);
        e1.setFont(new Font("Raleway",Font.BOLD,15));
        e1.setBackground(new Color(252,208,76));
        add(e1);
        e2=new JRadioButton("No");
        e2.setBounds(400,630,100,30);
        e2.setFont(new Font("Raleway",Font.BOLD,15));
        e2.setBackground(new Color(252,208,76));
        add(e2);
        ButtonGroup buttonGroup2=new ButtonGroup();
        buttonGroup2.add(e1);
        buttonGroup2.add(e2);

        next=new JButton("Next");
        next.setBounds(600,700,100,30);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBackground(Color.white);
        next.setForeground(Color.black);
        next.addActionListener(this);
        add(next);

        JLabel l12=new JLabel("Form No :");
        l12.setFont(new Font("Raleway",Font.BOLD,18));
        l12.setBounds(670,10,100,30);
        add(l12);
        JLabel l13=new JLabel(formno);
        l13.setFont(new Font("Raleway",Font.BOLD,18));
        l13.setBounds(760,10,100,30);
        add(l13);



        setLayout(null);
        setSize(850,800);
        setLocation(350,40);
        getContentPane().setBackground(new Color(252,208,76));
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String rel=(String) comboBox1.getSelectedItem();
        String cate=(String) comboBox2.getSelectedItem();
        String inco=(String) comboBox3.getSelectedItem();
        String educ=(String) comboBox4.getSelectedItem();
        String occ=(String) comboBox5.getSelectedItem();

        String pan=textpan.getText();
        String aad=textadhar.getText();
        String sec=null;
        if (r1.isSelected())
        {
            sec="Yes";
        } else if (r2.isSelected()) {
            sec="No";
        }
        String exacc=null;
        if (e1.isSelected())
        {
            exacc="Yes";
        } else if (e2.isSelected()) {
            exacc="No";
        }

        try{
            if (textpan.getText().equals(""))
            {
                JOptionPane.showMessageDialog(null,"Fill the all fields");
            }else {
                conn c2=new conn();
                String q2="insert into signuptwo values('"+formno+"','"+rel+"','"+cate+"','"+inco+"','"+educ+"','"+occ+"','"+pan+"','"+aad+"','"+sec+"','"+exacc+"')";
                c2.statement.executeUpdate(q2);
                new SignUp3(formno);
                setVisible(false);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new signup2("");
    }
}
