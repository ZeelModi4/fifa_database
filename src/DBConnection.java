import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class DBConnection {

    public static Connection getConnection(){

        Properties prop = new Properties();
        String fileName = "auth.cfg";

        try{
            FileInputStream configFile = new FileInputStream(fileName);
            prop.load(configFile);
            configFile.close();
        }catch(FileNotFoundException fnf){
            System.out.println("Could not find config file.");
            return null;
        }catch(IOException ioe){
            System.out.println("Error reading config file.");
            return null;
        }

        String username = (prop.getProperty("username"));
        String password = (prop.getProperty("password"));

        if (username == null || password == null){
            System.out.println("Username or password not provided.");
            return null;
        }

        String connectionUrl =
            "jdbc:sqlserver://uranium.cs.umanitoba.ca:1433;"
            + "database=cs3380;"
            + "user=" + username + ";"
            + "password=" + password + ";"
            + "encrypt=false;"
            + "trustServerCertificate=false;"
            + "loginTimeout=30;";

        try{
            return DriverManager.getConnection(connectionUrl);
        }catch(SQLException e){
            e.printStackTrace();
        }

        return null;
    }
}