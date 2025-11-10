import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
//See if you can modify the code to get the rating from the user!
import java.io.FileOutputStream;
import java.io.PrintWriter;



public class ListFilms {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Rating: ");
        String input = scanner.nextLine().toUpperCase();
        //Wahl%

        String sql = "SELECT film_id, title, release_year, rating FROM film where rating = ? ORDER BY title LIMIT 10;";

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, input);

            try (ResultSet rs = ps.executeQuery()) {
                System.out.printf("%-6s %-15s %-15s %-15s%n", "ID", "Title", "Release Year", "Rating");
                System.out.println("---------------------------------------------------");
                while (rs.next()) {
                    System.out.printf("%-6s %-15s %-15s %-15s%n",
                            rs.getInt("film_id"),
                            rs.getString("title"),
                            rs.getInt("release_year"),
                            rs.getString("rating"));


                    // ... after you create ResultSet rs = stmt.executeQuery("SELECT ... LIMIT 10");

                    try (FileOutputStream fos = new FileOutputStream("src/reports/films_list.csv", false);
                         PrintWriter pw = new PrintWriter(fos)) {

                        pw.println("film_id,title,release_year"); // header

                        while (rs.next()) {
                            int id = rs.getInt("film_id");
                            String title = rs.getString("title");
                            int year = rs.getInt("release_year");

                            // existing console output
                            System.out.printf("%-6d %-40s %-6d%n", id, title, year);

                            // CSV line mirrors the same fields
                            pw.println(id + "," + title + "," + year);
                        }
                        pw.flush();
                        System.out.println("CSV: wrote films_list.csv");
                    }

                }//ends our while
            }//ends our try ps.executeQuery()
        }//ends our try PreparedStatement ps

        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }//ends our catch Exception e
    }
}
