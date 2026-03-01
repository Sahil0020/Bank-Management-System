package bank.management.system;

import java.sql.*;
public class conn {
    Connection connection;
    static String url="jdbc:mysql://localhost:3306/bankmanagement";
    static String user="root";
    static String pass="Sahil@20";

    Statement statement;
    public conn()
    {
        try {
            connection= DriverManager.getConnection(url,user,pass);
            statement=connection.createStatement();
        }catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

    }
}
