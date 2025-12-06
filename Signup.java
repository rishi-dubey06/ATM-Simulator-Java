
import java.util.*;
import javax.swing.*;
import java.awt.*;
// import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

// cd "D:\java project\bank.management.system"
// javac -cp ".;lib/mysql-connector-j-9.1.0.jar" Signup.java Conn.java
// java -cp ".;lib/mysql-connector-j-9.1.0.jar" Signup

public class Signup extends JFrame implements ActionListener{

    long random;
    JTextField nameTextField,fnameTextField,dobTextField,emailTextField,addressTextField,cityTextField,stateTextField,pinTextField;
    JButton next;
    JRadioButton male,female,other,married,unmarried;

    Signup(){

        getContentPane().setBackground(Color.WHITE);

        setSize(850,800);
        setVisible(true);
        setTitle("Page 2: Additional Details");
        setLocation(350,10);
        setLayout(null);

        Random ran=new Random();
        random=Math.abs((ran.nextLong()%9000L)+1000L);

        JLabel formno=new JLabel("APPLICATION FORM NO. "+ random);
        formno.setFont(new Font("Raleway",Font.BOLD,38));
        formno.setBounds(140,20,600,40);
        add(formno);

        JLabel personDetails=new JLabel("Page 1: Personal Details");
        personDetails.setFont(new Font("Raleway",Font.BOLD,22));
        personDetails.setBounds(290,80,500,30);
        add(personDetails);

        JLabel name=new JLabel("Name:");
        name.setFont(new Font("Raleway",Font.BOLD,20));
        name.setBounds(100,140,70,30);
        add(name);

        nameTextField=new JTextField();
        nameTextField.setFont(new Font("raleway",Font.BOLD,14));
        nameTextField.setBounds(300,140,400,30);
        add(nameTextField);

        JLabel fname=new JLabel("Father's Name:");
        fname.setFont(new Font("Raleway",Font.BOLD,20));
        fname.setBounds(100,190,200,30);
        add(fname);

        fnameTextField=new JTextField();
        fnameTextField.setBounds(300,190,400,30);
        fnameTextField.setFont(new Font("Raleway",Font.BOLD,20));
        add(fnameTextField);

        JLabel dob=new JLabel("Date of Birth:");
        dob.setFont(new Font("Raleway",Font.BOLD,20));
        dob.setBounds(100,240,200,30);
        add(dob);

        dobTextField=new JTextField();
        dobTextField.setBounds(300,240,400,30);
        dobTextField.setFont(new Font("Raleway",Font.BOLD,20));
        add(dobTextField);

       

        JLabel gender=new JLabel("Gender");
        gender.setFont(new Font("Raleway",Font.BOLD,20));
        gender.setBounds(100,290,200,30);
        add(gender);

        male=new JRadioButton("Male");
        male.setBounds(300,290,100,30);
        male.setFont(new Font("Arial",Font.BOLD,20));
        male.setForeground(Color.BLACK);
        male.setBackground(Color.WHITE);
        add(male);

        female=new JRadioButton("Female");
        female.setBounds(450,290,100,30);
        female.setFont(new Font("Arial",Font.BOLD,20));
        female.setBackground(Color.WHITE);
        female.setForeground(Color.BLACK);
        add(female);

        ButtonGroup gendegroup=new ButtonGroup();
        gendegroup.add(female);
        gendegroup.add(male);

        JLabel email=new JLabel("Email Address:");
        email.setFont(new Font("Raleway",Font.BOLD,20));
        email.setBounds(100,340,200,30);
        add(email);

        emailTextField=new JTextField();
        emailTextField.setBounds(300,340,400,30);
        emailTextField.setFont(new Font("Arial",Font.BOLD,20));
        add(emailTextField);

        JLabel martial=new JLabel("Martial Status:");
        martial.setFont(new Font("Raleway",Font.BOLD,20));
        martial.setBounds(100,390,200,30);
        add(martial);

        married=new JRadioButton("Married");
        married.setBounds(300,390,100,30);
        married.setFont(new Font("Arial",Font.BOLD,20));
        married.setForeground(Color.BLACK);
        married.setBackground(Color.WHITE);
        add(married);

        unmarried=new JRadioButton("Unmarried");
        unmarried.setBounds(450,390,150,30);
        unmarried.setFont(new Font("Arial",Font.BOLD,20));
        unmarried.setBackground(Color.WHITE);
        unmarried.setForeground(Color.BLACK);
        add(unmarried);

        other=new JRadioButton("Other");
        other.setBounds(620,390,100,30);
        other.setFont(new Font("Arial",Font.BOLD,20));
        other.setBackground(Color.WHITE);
        other.setForeground(Color.BLACK);
        add(other);

        ButtonGroup martialGroup=new ButtonGroup();
        martialGroup.add(unmarried);
        martialGroup.add(other);
        martialGroup.add(married);

         JLabel address=new JLabel("Address:");
        address.setFont(new Font("Raleway",Font.BOLD,20));
        address.setBounds(100,440,200,30);
        add(address);

        addressTextField=new JTextField();
        addressTextField.setBounds(300,440,400,30);
        addressTextField.setFont(new Font("Arial",Font.BOLD,20));
        add(addressTextField);

        JLabel city=new JLabel("City:");
        city.setFont(new Font("Raleway",Font.BOLD,20));
        city.setBounds(100,490,200,30);
        add(city);

        cityTextField=new JTextField();
        cityTextField.setBounds(300,490,400,30);
        cityTextField.setFont(new Font("Arial",Font.BOLD,20));
        add(cityTextField);

        JLabel state=new JLabel("State:");
        state.setFont(new Font("Raleway",Font.BOLD,20));
        state.setBounds(100,540,200,30);
        add(state);

        stateTextField=new JTextField();
        stateTextField.setBounds(300,540,400,30);
        stateTextField.setFont(new Font("Arial",Font.BOLD,20));
        add(stateTextField);


        JLabel pincode=new JLabel("Pin Code:");
        pincode.setFont(new Font("Raleway",Font.BOLD,20));
        pincode.setBounds(100,590,200,30);
        add(pincode);

        pinTextField=new JTextField();
        pinTextField.setBounds(300,590,400,30);
        pinTextField.setFont(new Font("Arial",Font.BOLD,20));
        add(pinTextField);


        next=new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);

    }

    public void actionPerformed(ActionEvent ae){
        String formno=""+random; //long to string
        String name=nameTextField.getText();
        String fname=fnameTextField.getText();
        String dob=dobTextField.getText();
        String gender=null;
        if(male.isSelected()){
            gender="Male";
        }
        else if(female.isSelected()){
            gender="Female";
        }

        String email=emailTextField.getText();
        String marital=null;
        if(unmarried.isSelected()){
            marital="Unmarried";
        }
        else if(married.isSelected())
        {
            marital="Married";
        }
        else if(other.isSelected()){
            marital="Other";
        }

        String address=addressTextField.getText();
        String city=cityTextField.getText();
        String state=stateTextField.getText();
        String pin =pinTextField.getText();


        try{
            if(name.equals("")){
                JOptionPane.showMessageDialog(null,"Name is Required");
            }
            else{
                Conn c = new Conn();

                String query = "INSERT INTO signup (formno, name, father_name, dob, gender, email, marital_status, address, city, pin, state) VALUES ('"
                + formno + "','" + name + "','" + fname + "','" + dob + "','" + gender + "','" + email + "','" + marital + "','" 
                + address + "','" + city + "','" + pin + "','" + state + "')";
                c.s.executeUpdate(query);


                setVisible(false);
                new Signup2(formno).setVisible(true);
            }

        } catch(Exception e){
            System.out.println(e);
        }
    }
    

    public static void main(String args[]){
        new Signup();
    }

}
    
