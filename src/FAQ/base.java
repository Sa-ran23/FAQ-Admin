package FAQ;

import java.sql.*;
import java.util.Scanner;

public class base {

    static Scanner sc = new Scanner(System.in);

    //create FAQ
    public static void createfaq(){
        try {
            Connection con = conn.getConnection();
            System.out.println("Enter question: ");
            String question = sc.nextLine();

            System.out.println("Enter answer :");
            String answer = sc.nextLine();

            String sql = "INSERT INTO faqs(question,answer) VALUES(?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, question);
            ps.setString(2, answer);
            ps.executeUpdate();
            System.out.println("FAQ added successfully !");
        }catch (Exception e) {
            e.printStackTrace();
        }
    }

    // List FAQs
    public static void listFaqs(){
        try{
            Connection con = conn.getConnection();
            String sql = "SELECT * FROM faqs";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()){
                System.out.println(rs.getInt("id") + " | " + rs.getString("question") + " | Active: " + rs.getBoolean("is_active"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    // update FAQ Answer
    public static void updatefaq() {
        try {
            Connection con = conn.getConnection();

            System.out.println("Enter FAQ ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter new anser: ");
            String answer = sc.nextLine();
            String sql = "UPDATE faqs SET answer=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, answer);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("FAQ updated !");
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    //Delete FAQ
    public static void deletefaq(){
        try{
            Connection con = conn.getConnection();
            System.out.println("Enter FAQ ID: ");
            int id = sc.nextInt();
            String sql = "DELETE FROM faqs WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("FAQ deleted !");
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    //Toggle ACtive /InActive
    public static void toggleStatus(){
        try{
            Connection con = conn.getConnection();
            System.out.println("Enter FAQ ID: ");
            int id = sc.nextInt();
            String sql = "UPDATE faqs SET is_active = NOT is_active WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Status toggled!");
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}





