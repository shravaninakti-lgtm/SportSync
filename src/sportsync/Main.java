package sportsync;

import java.sql.*;
import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static Connection con;

    public static void main(String[] args) throws Exception {

        con = DBConnection.connect();

        while (true) {

            System.out.println("\n===== SPORTSYNC =====");
            System.out.println("1. Add Tournament");
            System.out.println("2. View Tournaments");
            System.out.println("3. Search Tournament");
            System.out.println("4. Update Tournament");
            System.out.println("5. Delete Tournament");
            System.out.println("6. Generate Report");
            System.out.println("7. Exit");

            try {
                int choice = Integer.parseInt(input("Enter choice: "));

                switch (choice) {
                    case 1: add(); break;
                    case 2: search(); break;
                    case 3: search(getId()); break;
                    case 4: update(); break;
                    case 5: delete(); break;
                    case 6:
                        Report r = new Report();
                        r.start();
                        r.join();
                        break;
                    case 7:
                        con.close();
                        return;
                    default:
                        System.out.println("Invalid Choice");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    static String input(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    static int getId() {
        return Integer.parseInt(input("Tournament ID: "));
    }

    // Accept tournament details
    static Tournament details(int id) {

        String name = input("Tournament Name: ");
        String sport = input("Sport: ");
        String date = input("Date (YYYY-MM-DD): ");
        int teams = Integer.parseInt(input("Total Teams: "));

        System.out.println("1. Upcoming");
        System.out.println("2. Ongoing");
        System.out.println("3. Completed");
        System.out.println("4. Cancelled");

        int ch = Integer.parseInt(input("Select Status: "));

        String status, winner = "Not Declared";

        switch (ch) {
            case 1: status = "Upcoming"; break;
            case 2: status = "Ongoing"; break;
            case 3:
                status = "Completed";
                winner = input("Enter Winning Team: ");
                break;
            case 4:
                status = "Cancelled";
                winner = "Not Applicable";
                break;
            default:
                throw new IllegalArgumentException("Invalid Status");
        }

        if (id <= 0 || name.isEmpty() || sport.isEmpty()
                || teams < 2 || winner.isEmpty()) {
            throw new IllegalArgumentException("Invalid tournament details");
        }

        return new Tournament(id, name, sport, date,
                              teams, status, winner);
    }

    // Add Tournament
    static void add() throws Exception {

        int id = getId();

        if (search(id)) {
            System.out.println("Tournament ID Already Exists");
            return;
        }

        Tournament t = details(id);

        save(t, "INSERT INTO tournaments "
              + "(name,sport,tournament_date,total_teams,status,winner,id)"
              + " VALUES(?,?,?,?,?,?,?)");
    }

    // Update Tournament
    static void update() throws Exception {

        int id = getId();

        if (!search(id)) {
            System.out.println("Tournament Not Found");
            return;
        }

        System.out.println("\nEnter Updated Details:");

        Tournament t = details(id);

        save(t, "UPDATE tournaments SET name=?,sport=?,"
              + "tournament_date=?,total_teams=?,status=?,winner=?"
              + " WHERE id=?");
    }

    // Save data in database
    static void save(Tournament t, String sql) throws Exception {

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.name);
            ps.setString(2, t.sport);
            ps.setDate(3, java.sql.Date.valueOf(t.date));
            ps.setInt(4, t.teams);
            ps.setString(5, t.status);
            ps.setString(6, t.winner);
            ps.setInt(7, t.id);

            ps.executeUpdate();
            System.out.println("Tournament Saved Successfully");
        }
    }

    // View all tournaments
    static void search() throws Exception {

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM tournaments")) {

            while (rs.next()) {
                display(rs);
            }
        }
    }

    // Search by ID - Method Overloading
    static boolean search(int id) throws Exception {

        try (PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM tournaments WHERE id=?")) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    display(rs);
                    return true;
                }
                return false;
            }
        }
    }

    // Display tournament
    static void display(ResultSet rs) throws Exception {

        System.out.println("\nID: " + rs.getInt("id"));
        System.out.println("Name: " + rs.getString("name"));
        System.out.println("Sport: " + rs.getString("sport"));
        System.out.println("Date: " + rs.getString("tournament_date"));
        System.out.println("Teams: " + rs.getInt("total_teams"));
        System.out.println("Status: " + rs.getString("status"));
        System.out.println("Winner: " + rs.getString("winner"));
    }

    // Delete Tournament
    static void delete() throws Exception {

        int id = getId();

        if (!search(id)) {
            System.out.println("Tournament Not Found");
            return;
        }

        if (input("Confirm Delete (yes/no): ").equalsIgnoreCase("yes")) {

            try (PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM tournaments WHERE id=?")) {

                ps.setInt(1, id);
                ps.executeUpdate();

                System.out.println("Tournament Deleted");
            }
        }
    }
}