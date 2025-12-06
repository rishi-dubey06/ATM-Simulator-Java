
import java.util.*;
import javax.swing.*;
import java.awt.*;
// import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class Signup2 extends JFrame implements ActionListener{

    JTextField panTextField,aadharTextField;
    JButton next;
    JRadioButton yes,no,eyes,eno;
    JComboBox religion,category,income,education,occupation;
    String formno;

    Signup2(String formno){

        this.formno=formno;
        getContentPane().setBackground(Color.WHITE);

        setSize(850,800);
        setVisible(true);
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
        setLocation(350,10);
        setLayout(null);

        


        JLabel additionalDetails=new JLabel("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway",Font.BOLD,22));
        additionalDetails.setBounds(290,80,500,30);
        add(additionalDetails);

        JLabel name=new JLabel("Religion:");
        name.setFont(new Font("Raleway",Font.BOLD,20));
        name.setBounds(100,140,100,30);
        add(name);

        String[] valReligion={"Hindu","Muslim","Sikh","Christian","Other"};
        religion=new JComboBox(valReligion);

        religion.setFont(new Font("raleway",Font.BOLD,14));
        religion.setBounds(300,140,400,30);
        setBackground(Color.WHITE);
        add(religion);
        

        JLabel fname=new JLabel("Category:");
        fname.setFont(new Font("Raleway",Font.BOLD,20));
        fname.setBounds(100,190,200,30);
        add(fname);


        String[] valcategory={"General","OBC","SC","ST","Other"};
        category=new JComboBox<>(valcategory);
        category.setBounds(300,190,400,30);
        category.setFont(new Font("Raleway",Font.BOLD,20));
        category.setBackground(Color.WHITE);
        add(category);

        JLabel dob=new JLabel("Income:");
        dob.setFont(new Font("Raleway",Font.BOLD,20));
        dob.setBounds(100,240,200,30);
        add(dob);

        String[] valincome={"null","<150000","<250000","upto 1000000"};
        income=new JComboBox(valincome);
        income.setBounds(300,240,400,30); 
        income.setFont(new Font("Raleway",Font.BOLD,20));
        income.setBackground(Color.WHITE);
        add(income);

        JLabel gender=new JLabel("Educational");
        gender.setFont(new Font("Raleway",Font.BOLD,20));
        gender.setBounds(100,290,200,30);
        add(gender);

        String[] educationValues={"Non Graduation","Graduate","Post Graduation","Doctrate","Other"};
        education=new JComboBox(educationValues);
        education.setBounds(300,315,400,30); 
        education.setFont(new Font("Raleway",Font.BOLD,20));
        education.setBackground(Color.WHITE);
        add(education);

        
        JLabel email=new JLabel("Qualification:");
        email.setFont(new Font("Raleway",Font.BOLD,20));
        email.setBounds(100,315,200,30);
        add(email);

       

        JLabel martial=new JLabel("Occupation:");
        martial.setFont(new Font("Raleway",Font.BOLD,20));
        martial.setBounds(100,390,200,30);
        add(martial);

        String[] occupationValues={"Salaried","Self Employed","Bussiness","Student","Retired","Other"};
        occupation=new JComboBox(occupationValues);
        occupation.setBounds(300,390,400,30); 
        occupation.setFont(new Font("Raleway",Font.BOLD,20));
        occupation.setBackground(Color.WHITE);
        add(occupation);

       
        JLabel pan=new JLabel("PAN NO.:");
        pan.setFont(new Font("Raleway",Font.BOLD,20));
        pan.setBounds(100,440,200,30);
        add(pan);

        panTextField=new JTextField();
        panTextField.setBounds(300,440,400,30);
        panTextField.setFont(new Font("Arial",Font.BOLD,20));
        add(panTextField);

        JLabel aadhar=new JLabel("Aadhar No.:");
        aadhar.setFont(new Font("Raleway",Font.BOLD,20));
        aadhar.setBounds(100,490,200,30);
        add(aadhar);

        aadharTextField=new JTextField();
        aadharTextField.setBounds(300,490,400,30);
        aadharTextField.setFont(new Font("Arial",Font.BOLD,20));
        add(aadharTextField);

        JLabel state=new JLabel("Senior Citizen:");
        state.setFont(new Font("Raleway",Font.BOLD,20));
        state.setBounds(100,540,200,30);
        add(state);

        yes=new JRadioButton("Yes");
        yes.setBackground(Color.BLACK);
        yes.setForeground(Color.WHITE);
        yes.setBounds(300,540,80,30);
        add(yes);

        no=new JRadioButton("No");
        no.setBackground(Color.BLACK);
        no.setForeground(Color.WHITE);
        no.setBounds(400,540,80,30);
        add(no);

        ButtonGroup senior=new ButtonGroup();
        senior.add(no);
        senior.add(yes);

        JLabel pincode=new JLabel("Exisiting Account");
        pincode.setFont(new Font("Raleway",Font.BOLD,20));
        pincode.setBounds(100,590,200,30);
        add(pincode);

        eyes=new JRadioButton("Yes");
        eyes.setBackground(Color.BLACK);
        eyes.setForeground(Color.WHITE);
        eyes.setBounds(300,590,80,30);
        add(eyes);

        eno=new JRadioButton("No");
        eno.setBackground(Color.BLACK);
        eno.setForeground(Color.WHITE);
        eno.setBounds(400,590,80,30);
        add(eno);

        ButtonGroup exitingAccount=new ButtonGroup();
        exitingAccount.add(eno);
        exitingAccount.add(eyes);

        next=new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);

    }

    public void actionPerformed(ActionEvent ae){
        String sreligion=(String) religion.getSelectedItem();
        String scategory=(String) category.getSelectedItem();
        String sincome=(String) income.getSelectedItem();
        String seducation=(String) education.getSelectedItem();
        String soccupation=(String) occupation.getSelectedItem();


        String seniorcitizen=null;
        if(yes.isSelected()){
            seniorcitizen="Yes";
        }
        else if(no.isSelected()){
            seniorcitizen="No";
        }

        
        String exisitingAccount=null;
        if(eyes.isSelected()){
            exisitingAccount="Yes";
        }
        else if(eno.isSelected())
        {
            exisitingAccount="No";
        }

        String span=panTextField.getText();
        String saadhar=aadharTextField.getText();

        try{
           
                Conn c = new Conn();

                String query = "INSERT INTO signup2 (formno, religion, category, income, education, occupation, pan, aadhar, seniorcitizen,exisitingaccount) VALUES ('"+formno+"','"+sreligion+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"','"+span+"','"+saadhar+"','"+seniorcitizen+"','"+exisitingAccount+"')";
                c.s.executeUpdate(query);

            //sigup3 object
            setVisible(false);
            new Signup3(formno).setVisible(true);;

        } catch(Exception e){
            System.out.println(e);
        }
    }
    

    public static void main(String args[]){
        new Signup2("");
    }

}
    

