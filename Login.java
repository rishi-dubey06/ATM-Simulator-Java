// package bank.management.system;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.sql.*;


public class Login  extends JFrame implements ActionListener{

        JButton login,signup,clear;
        JTextField cardTextField;
        JPasswordField pinTextField;

    Login()
    {

        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("logo.jpg"));
        Image i2=i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label=new JLabel(i3);
        label.setBounds(70,10,100,100);

        add(label);

        JLabel text=new JLabel("Welcome to ATM");
        text.setBounds(200,40,400,40);
        text.setFont(new Font("Osward",Font.BOLD,38));
        add(text);

        JLabel cardno = new JLabel("Card No:");
        cardno.setBounds(120,150,150,40);
        cardno.setFont(new Font("Raleway",Font.BOLD,28));
        add(cardno);

        cardTextField=new JTextField();
        cardTextField.setBounds(300,150,230,40);
        cardTextField.setFont(new Font("Arial",Font.BOLD,28));
        add(cardTextField);

        JLabel pin = new JLabel("PIN :");
        pin.setBounds(120,220,400,40);
        pin.setFont(new Font("Raleway",Font.BOLD,28));
        add(pin);

        pinTextField=new JPasswordField();
        pinTextField.setBounds(300,220,230,40);
        pinTextField.setFont(new Font("Arial",Font.BOLD,28));
        add(pinTextField);

        login=new JButton("SIGN IN");
        login.setBounds(300,300,100,30);
        add(login);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);


        clear=new JButton("CLEAR");
        clear.setBounds(430,300,100,30);
        add(clear);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);

        signup=new JButton("SIGNUP");
        signup.setBounds(300,350,230,30);
        add(signup);
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.addActionListener(this);

        getContentPane().setBackground(Color.WHITE);

        

        setSize(800,480);
        setVisible(true);
        setLocation(350,200);



    }

    public void actionPerformed(ActionEvent ae){

        if(ae.getSource()==clear){
            cardTextField.setText("");
            pinTextField.setText("");
        }
        else if(ae.getSource()==login){
            Conn conn=new Conn();
            String cardnumber=cardTextField.getText();
            String pinnumber=pinTextField.getText();
            String query="select * from login where cardnumber= '"+cardnumber+"'and pin = '"+pinnumber+"'";

            try{

                ResultSet rs=conn.s.executeQuery((query));
                if(rs.next()){
                    setVisible(false);
                    new Transactions(pinnumber).setVisible(true);
                }
                else{
                    JOptionPane.showMessageDialog(null,"Incorrect Card Number or Pin");
                }

            }catch(Exception e)
            {
                System.out.println(e);
            }


        }
        else if(ae.getSource()==signup){
            setVisible(false);
            new Signup().setVisible(true);
        }

    }
    public static void main(String args[]){

        new Login();

    }
}
