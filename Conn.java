import java.sql.*;
// import 


public class Conn {

    // 5 step in jdbc
    // -----1>Register the Driver
    // -----2>Create Connection
    // -----3>Create Statement
    // -----4>Execute Query
    // -----5>Close Connection
        Connection c;
        Statement s;

    public Conn(){

       
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/bankmanagementsystem",
    "root",
    "rd@2"
);

            s=c.createStatement();
        }catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
