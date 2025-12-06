
import java.awt.Color;
import java.sql.*;
import javax.swing.*;

public class MiniStatement extends JFrame{


    MiniStatement(String pinnumber){

        setTitle( "Mini Statement ");
        setLayout(null);

        JLabel mini=new JLabel();
        mini.setBounds(20,120,350,400); 
        add(mini);

        JLabel bank=new JLabel("Indian Bank");
        bank.setBounds(150,20,100,20);
        add(bank);

        JLabel card=new JLabel();
        card.setBounds(20,80,300,20);
        add(card);

        try{
                Conn conn=new Conn();
                ResultSet rs=conn.s.executeQuery("select * from login where pin = '"+pinnumber+"'");

                while(rs.next()){
                    card.setText("Card Number: "+ rs.getString("cardnumber").substring(0,4)+"XXXXXXXX" + rs.getString("cardnumber").substring(12));
                }
        }catch(Exception e){
            System.out.println(e);
        }

        try{
    Conn conn=new Conn();
    ResultSet rs=conn.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");

    String data = "<html>";   // open once

    while(rs.next()){
        data += rs.getString("date") 
            + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
            + rs.getString("type") 
            + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
            + rs.getString("amount")
            + "<br><br>";
    }

    data += "</html>";   // close once
    mini.setText(data);

}catch(Exception e){
    System.out.println(e);
}


        setSize(400,600);
        setLocation(20,20);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
        

    }

    public static void main(String[] args) {
        new MiniStatement("");
    }
    
}
