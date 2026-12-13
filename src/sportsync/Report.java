package sportsync;

import java.sql.*;
import java.io.*;
import java.util.*;

public class Report extends Thread {

    public void run() {

        new File("reports").mkdirs();

        ArrayList<String> records = new ArrayList<>();

        try (Connection con = DBConnection.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM tournaments");
             FileWriter fw = new FileWriter("reports/report.txt")) {

            while (rs.next()) {

                records.add(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("sport") + " | " +
                    rs.getString("tournament_date") + " | " +
                    rs.getInt("total_teams") + " | " +
                    rs.getString("status") + " | " +
                    rs.getString("winner")
                );
            }

            fw.write("ID | Name | Sport | Date | Teams | Status | Winner\n");

            for (String record : records) {
                fw.write(record + "\n");
            }

            System.out.println("Report Generated Successfully");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}