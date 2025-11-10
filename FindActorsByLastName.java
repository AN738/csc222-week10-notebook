import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import java.io.FileOutputStream;
import java.io.PrintWriter;


public class FindActorsByLastName {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first few letters of last name: ");
        String input = scanner.nextLine().toUpperCase() + "%";
        //Wahl%

        String sql = "SELECT actor_id, first_name, last_name FROM actor WHERE last_name LIKE ? ORDER BY last_name;";

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, input);

            try (ResultSet rs = ps.executeQuery()) {
                System.out.printf("%-6s %-15s %-15s%n", "ID", "First", "Last");
                System.out.println("-----------------------------------");
                while (rs.next()) {
                    System.out.printf("%-6d %-15s %-15s%n",
                            rs.getInt("actor_id"),
                            rs.getString("first_name"),
                            rs.getString("last_name"));
                }//ends our while rs.next


                // after ps.setString(1, input); and you have ResultSet rs
                String out = "src/reports/actors_" + input.replace("%","") + ".csv";

                try (FileOutputStream fos = new FileOutputStream(out, false);
                     PrintWriter pw = new PrintWriter(fos)) {

                    pw.println("actor_id,first_name,last_name");

                    while (rs.next()) {
                        int id = rs.getInt("actor_id");
                        String first = rs.getString("first_name");
                        String last  = rs.getString("last_name");

                        // existing console print
                        System.out.printf("%-6d %-15s %-15s%n", id, first, last);

                        // CSV line
                        pw.println(id + "," + first + "," + last);
                    }
                    pw.flush();
                    System.out.println("CSV: wrote " + out);
                }




            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
