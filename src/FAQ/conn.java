package FAQ;

import java.sql.Connection;
import java.sql.DriverManager;

public class conn {

    public static Connection getConnection(){
        try {
            String url = "jdbc:mysql://localhost:3306/faq_db";
            String user = "root";
            String pass = "";

            return DriverManager.getConnection(url, user, pass);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
